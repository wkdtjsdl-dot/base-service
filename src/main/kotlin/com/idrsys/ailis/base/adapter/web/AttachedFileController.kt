package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.attachedfile.AttachedFileGroupCreateCommand
import com.idrsys.ailis.base.application.dto.response.AttachedFileResponse
import com.idrsys.ailis.base.application.usecase.AttachedFileUseCase
import com.idrsys.ailis.base.domain.enums.AttachedFileType
import com.idrsys.ailis.base.domain.model.AttachedFile
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin
import com.idrsys.reactive.config.ReactiveUploadProperties
import com.idrsys.reactive.upload.AttachedFileDto
import com.idrsys.reactive.upload.ReactiveUploader
import com.idrsys.web.annotation.JwtAuthorization
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.enums.ParameterIn
import io.swagger.v3.oas.annotations.tags.Tag
import kotlinx.coroutines.flow.Flow
import org.springdoc.core.annotations.ParameterObject
import org.springframework.core.io.buffer.DataBuffer
import org.springframework.http.ContentDisposition
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.http.codec.multipart.FilePart
import org.springframework.web.bind.annotation.*
import java.nio.charset.StandardCharsets
import java.nio.file.Path
import kotlin.io.path.*

@RestController
@RequestMapping("/api/attachements")
@Tag(name = "AttachedFileController", description = "첨부파일 업로드 Controller")
class AttachedFileController(private val uploader: ReactiveUploader, private val uploadConfig: ReactiveUploadProperties, private val attachedFileUseCase: AttachedFileUseCase) {

    @PostMapping("/upload/{fileType}")
    @Operation(summary = "uploadAttachedFile", description = "첨부파일 upload")
    @Parameter(name = "fileType", description = "첨부파일 유형", `in` = ParameterIn.PATH)
    suspend fun uploadAttachedFile(
        @PathVariable("fileType") fileType: AttachedFileType,
        @RequestPart("file") @Parameter(description = "업로드 파일") file: FilePart,
        @Parameter(description = "동적 경로 파라미터 (예: tst_cd=LAB001)", hidden = true)
        @RequestParam(required = false) pathParams: Map<String, String>?
    ): ResponseEntity<AttachedFileDto> {
        val bucketName = if (fileType.isSecureBucket()) uploadConfig.s3.secureBucket ?: "" else uploadConfig.s3.bucket ?: ""
        val attachedFile = uploader.upload(file, fileType.toUploadType(bucketName, uploadConfig.subPaths[fileType.name] ?: "", pathParams))
        return ResponseEntity.ok(attachedFile)
    }

    @PostMapping
    @Operation(summary = "saveAttachedFiles", description = "첨부파일 그룹 생성 (기존 파일 재사용 + 새 파일 추가)")
    suspend fun saveAttachedFiles(@RequestBody request: AttachedFileGroupCreateCommand, @JwtAuthorization @Parameter(hidden = true) auth: AuthenticationAdmin): ResponseEntity<AttachedFileResponse> {
        val attachedFileGroupId = attachedFileUseCase.saveAttachedFiles(request, auth.adminId)
        return ResponseEntity.ok(AttachedFileResponse(attachedFileGroupId))
    }

    @GetMapping("/{id}")
    @Operation(summary = "getAttachedFile", description = "첨부파일 상세 조회")
    @Parameter(name = "id", description = "첨부파일 ID", `in` = ParameterIn.PATH)
    suspend fun getAttachedFile(@PathVariable("id") id: String): ResponseEntity<AttachedFile> =
        ResponseEntity.ok(attachedFileUseCase.getAttachedFile(id))

    @GetMapping("/byids")
    @Operation(summary = "getAttachedFileListByIds", description = "ids 첨부파일 목록 조회")
    @Parameter(name = "ids", description = "첨부파일 ID 리스트", `in` = ParameterIn.QUERY)
    suspend fun getAttachedFileListByIds(@RequestParam("ids") ids: List<String>): ResponseEntity<List<AttachedFile>> =
        ResponseEntity.ok(attachedFileUseCase.getAttachedFileListByIds(ids))
//        attachedFileUseCase.getAttachedFileList(ids).run {
//            ResponseEntity.ok(this.map { mapper.toAttachedFileRespDto(it) })
//        }

    @GetMapping("/by-groupid/{groupId}")
    @Operation(summary = "getAttachedFilesByGroupId", description = "첨부파일그룹아이디로 첨부파일 목록 조회")
    @Parameter(name = "groupId", description = "첨부파일 Group ID", `in` = ParameterIn.PATH)
    suspend fun getAttachedFilesByGroupId(@PathVariable("groupId") groupId: String): ResponseEntity<List<AttachedFile>> =
        ResponseEntity.ok(attachedFileUseCase.getAttachedFilesByGroupId(groupId))

    @GetMapping("/image/{id}")
    @Operation(summary = "downloadImage", description = "이미지 첨부파일 다운로드")
    @Parameter(name = "id", description = "첨부파일 ID", `in` = ParameterIn.PATH)
    suspend fun downloadImage(
        @PathVariable("id") id: String,
        @JwtAuthorization @Parameter(hidden = true) auth: AuthenticationAdmin
    ): ResponseEntity<Flow<DataBuffer>> {
        val attachedFile = attachedFileUseCase.getAttachedFile(id)

        // 1. MediaType 결정
        val mediaType = when (attachedFile.fileExtension) {
            "png" -> MediaType.IMAGE_PNG
            "gif" -> MediaType.IMAGE_GIF
            "jpg", "jpeg" -> MediaType.IMAGE_JPEG
            else -> MediaType.APPLICATION_OCTET_STREAM
        }

        // 2. Bucket 이름 결정
        val bucketName = if (attachedFile.fileType.isSecureBucket()) {
            uploadConfig.s3.secureBucket
        } else {
            uploadConfig.s3.bucket
        } ?: ""

        // 3. 전체 경로 구성 (Path Traversal 공격 방어)
        val fullPath = buildSecureFilePath(
            uploadConfig.uploadRoot,
            attachedFile.filePath,
            attachedFile.fileName
        )

        // 4. Reactive 스트리밍 다운로드
        val dataBufferFlow = uploader.getObject(fullPath.toString(), bucketName)

        // 5. ResponseEntity 반환
        return ResponseEntity.ok()
            .contentType(mediaType)
            .header(
                HttpHeaders.CONTENT_DISPOSITION,
                ContentDisposition.inline()
                    .filename(attachedFile.orgFileName, StandardCharsets.UTF_8)
                    .build()
                    .toString()
            )
            .body(dataBufferFlow)
    }

    @GetMapping("/download/{id}")
    @Operation(summary = "downloadFile", description = "첨부파일 다운로드")
    @Parameter(name = "id", description = "첨부파일 ID", `in` = ParameterIn.PATH)
    suspend fun downloadFile(
        @PathVariable("id") id: String,
        @JwtAuthorization @Parameter(hidden = true) auth: AuthenticationAdmin
    ): ResponseEntity<Flow<DataBuffer>> {
        val attachedFile = attachedFileUseCase.getAttachedFile(id)

        // 1. Bucket 이름 결정
        val bucketName = if (attachedFile.fileType.isSecureBucket() == true) {
            uploadConfig.s3.secureBucket
        } else {
            uploadConfig.s3.bucket
        } ?: ""

        // 2. 전체 경로 구성 (Path Traversal 공격 방어)
        val fullPath = buildSecureFilePath(
            uploadConfig.uploadRoot,
            attachedFile.filePath,
            attachedFile.fileName
        )

        // 3. Reactive 스트리밍 다운로드
        val dataBufferFlow = uploader.getObject(fullPath.toString(), bucketName)

        // 4. ResponseEntity 반환
        return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .header(
                HttpHeaders.CONTENT_DISPOSITION,
                ContentDisposition.attachment()
                    .filename(attachedFile.orgFileName, StandardCharsets.UTF_8)
                    .build()
                    .toString()
            )
            .body(dataBufferFlow)
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "deleteAttachedFile", description = "첨부파일 삭제")
    @Parameter(name = "id", description = "삭제 대상 첨부파일 ID", `in` = ParameterIn.PATH)
    suspend fun deleteAttachedFile(@PathVariable("id") id: String, @JwtAuthorization @Parameter(hidden = true) auth: AuthenticationAdmin) {
        attachedFileUseCase.deleteAttachedFile(id, auth.adminId)
    }

    /**
     * 안전한 파일 경로를 구성합니다.
     * Path Traversal 공격을 방어하기 위해 경로를 정규화하고 검증합니다.
     *
     * @param basePath 업로드 루트 경로
     * @param filePath 하위 디렉토리 경로
     * @param fileName 파일명
     * @return 정규화되고 검증된 전체 파일 경로
     * @throws IllegalArgumentException Path Traversal 공격이 감지된 경우
     */
    private fun buildSecureFilePath(
        basePath: String,
        filePath: String,
        fileName: String
    ): Path {
        val base = Path(basePath).normalize()
        val full = base
            .resolve(filePath.removePrefix("/"))
            .resolve(fileName)
            .normalize()

        require(full.startsWith(base)) {
            "Invalid file path: path traversal detected for file $fileName"
        }

        return full
    }
}

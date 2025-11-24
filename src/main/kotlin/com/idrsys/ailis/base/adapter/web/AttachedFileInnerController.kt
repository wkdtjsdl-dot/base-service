package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.attachedfile.AttachedFileGroupCreateCommand
import com.idrsys.ailis.base.application.dto.response.AttachedFileResponse
import com.idrsys.ailis.base.application.usecase.AttachedFileUseCase
import com.idrsys.ailis.base.domain.model.AttachedFile
import com.idrsys.reactive.config.ReactiveUploadProperties
import com.idrsys.reactive.upload.ReactiveUploader
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.enums.ParameterIn
import io.swagger.v3.oas.annotations.tags.Tag
import kotlinx.coroutines.flow.Flow
import org.springframework.core.io.buffer.DataBuffer
import org.springframework.http.ContentDisposition
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.nio.charset.StandardCharsets

@RestController
@RequestMapping("/api/inner/attachments")
@Tag(name = "AttachedFileInnerController", description = "내부용 첨부파일 Controller")
class AttachedFileInnerController(
    private val attachedFileUseCase: AttachedFileUseCase,
    private val uploader: ReactiveUploader,
    private val uploadConfig: ReactiveUploadProperties
) {

    @PostMapping
    @Operation(summary = "saveAttachedFiles", description = "내부 서비스용 첨부파일 그룹 생성")
    suspend fun saveAttachedFiles(
        @RequestBody request: AttachedFileGroupCreateCommand,
        @RequestParam creatorId: String
    ): AttachedFileResponse {
        val attachedFileGroupId = attachedFileUseCase.saveAttachedFiles(request, creatorId)
        return AttachedFileResponse(attachedFileGroupId)
    }

    @GetMapping("/{id}")
    @Operation(summary = "getAttachedFile", description = "내부 서비스용 첨부파일 상세 조회")
    @Parameter(name = "id", description = "첨부파일 ID", `in` = ParameterIn.PATH)
    suspend fun getAttachedFile(@PathVariable("id") id: String): ResponseEntity<AttachedFile> =
        ResponseEntity.ok(attachedFileUseCase.getAttachedFile(id))

    @GetMapping("/byids")
    @Operation(summary = "getAttachedFileListByIds", description = "내부 서비스용 여러 첨부파일 조회")
    @Parameter(name = "ids", description = "첨부파일 ID 리스트", `in` = ParameterIn.QUERY)
    suspend fun getAttachedFileListByIds(@RequestParam("ids") ids: List<String>): ResponseEntity<List<AttachedFile>> =
        ResponseEntity.ok(attachedFileUseCase.getAttachedFileListByIds(ids))

    @GetMapping("/bygroup")
    @Operation(summary = "getAttachedFilesByGroupId", description = "내부 서비스용 그룹 ID로 첨부파일 목록 조회")
    @Parameter(name = "groupId", description = "첨부파일 그룹 ID", `in` = ParameterIn.QUERY)
    suspend fun getAttachedFilesByGroupId(@RequestParam("groupId") groupId: String): ResponseEntity<List<AttachedFile>> =
        ResponseEntity.ok(attachedFileUseCase.getAttachedFilesByGroupId(groupId))

    @GetMapping("/image/{id}")
    @Operation(summary = "downloadImage", description = "내부 서비스용 이미지 다운로드")
    @Parameter(name = "id", description = "첨부파일 ID", `in` = ParameterIn.PATH)
    suspend fun downloadImage(@PathVariable("id") id: String): ResponseEntity<Flow<DataBuffer>> {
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

        // 3. 전체 경로 구성
        val fullPath = buildString {
            append(uploadConfig.uploadRoot)
            append(attachedFile.filePath)
            append("/")
            append(attachedFile.fileName)
        }

        // 4. Reactive 스트리밍 다운로드
        val dataBufferFlow = uploader.getObject(fullPath, bucketName)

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
    @Operation(summary = "downloadFile", description = "내부 서비스용 파일 다운로드")
    @Parameter(name = "id", description = "첨부파일 ID", `in` = ParameterIn.PATH)
    suspend fun downloadFile(@PathVariable("id") id: String): ResponseEntity<Flow<DataBuffer>> {
        val attachedFile = attachedFileUseCase.getAttachedFile(id)

        // 1. Bucket 이름 결정
        val bucketName = if (attachedFile.fileType.isSecureBucket() == true) {
            uploadConfig.s3.secureBucket
        } else {
            uploadConfig.s3.bucket
        } ?: ""

        // 2. 전체 경로 구성
        val fullPath = buildString {
            append(uploadConfig.uploadRoot)
            append(attachedFile.filePath)
            append("/")
            append(attachedFile.fileName)
        }

        // 3. Reactive 스트리밍 다운로드
        val dataBufferFlow = uploader.getObject(fullPath, bucketName)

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
}

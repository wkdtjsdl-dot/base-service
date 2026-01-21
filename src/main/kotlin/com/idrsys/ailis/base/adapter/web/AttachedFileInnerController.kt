package com.idrsys.ailis.base.adapter.web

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
import java.nio.file.Path
import kotlin.io.path.Path

@RestController
@RequestMapping("/api/inner/attachements")
@Tag(name = "AttachedFileInnerController", description = "내부용 첨부파일 Controller")
class AttachedFileInnerController(
    private val attachedFileUseCase: AttachedFileUseCase,
    private val uploader: ReactiveUploader,
    private val uploadConfig: ReactiveUploadProperties
) {

    @GetMapping("/{id}")
    @Operation(summary = "getAttachedFile", description = "내부용 첨부파일 상세 조회")
    @Parameter(name = "id", description = "첨부파일 ID", `in` = ParameterIn.PATH)
    suspend fun getAttachedFile(@PathVariable("id") id: String): ResponseEntity<AttachedFile> =
        ResponseEntity.ok(attachedFileUseCase.getAttachedFile(id))

    @GetMapping("/byids")
    @Operation(summary = "getAttachedFileListByIds", description = "내부용 ids 첨부파일 목록 조회")
    @Parameter(name = "ids", description = "첨부파일 ID 리스트", `in` = ParameterIn.QUERY)
    suspend fun getAttachedFileListByIds(@RequestParam("ids") ids: List<String>): ResponseEntity<List<AttachedFile>> =
        ResponseEntity.ok(attachedFileUseCase.getAttachedFileListByIds(ids))

    @GetMapping("/by-groupid/{groupId}")
    @Operation(summary = "getAttachedFilesByGroupId", description = "내부용 첨부파일그룹아이디로 첨부파일 목록 조회")
    @Parameter(name = "groupId", description = "첨부파일 Group ID", `in` = ParameterIn.PATH)
    suspend fun getAttachedFilesByGroupId(@PathVariable("groupId") groupId: String): ResponseEntity<List<AttachedFile>> =
        ResponseEntity.ok(attachedFileUseCase.getAttachedFilesByGroupId(groupId))

    @GetMapping("/download/{id}")
    @Operation(summary = "downloadFile", description = "내부용 첨부파일 다운로드")
    @Parameter(name = "id", description = "첨부파일 ID", `in` = ParameterIn.PATH)
    suspend fun downloadFile(@PathVariable("id") id: String): ResponseEntity<Flow<DataBuffer>> {
        val attachedFile = attachedFileUseCase.getAttachedFile(id)

        val bucketName = if (attachedFile.fileType.isSecureBucket()) {
            uploadConfig.s3.secureBucket
        } else {
            uploadConfig.s3.bucket
        } ?: ""

        val fullPath = buildSecureFilePath(
            uploadConfig.uploadRoot,
            attachedFile.filePath,
            attachedFile.fileName
        )

        val dataBufferFlow = uploader.getObject(fullPath.toString(), bucketName)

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

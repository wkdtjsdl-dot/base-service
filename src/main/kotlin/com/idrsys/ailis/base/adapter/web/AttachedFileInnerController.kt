package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.attachedfile.AttachedFileCreateCommand
import com.idrsys.ailis.base.application.dto.response.AttachedFileResponse
import com.idrsys.ailis.base.application.usecase.AttachedFileUseCase
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/inner/attachments")
@Tag(name = "AttachedFileInnerController", description = "내부용 첨부파일 Controller")
class AttachedFileInnerController(
    private val attachedFileUseCase: AttachedFileUseCase
) {

    @PostMapping
    @Operation(summary = "saveAttachedFiles", description = "내부 서비스용 첨부파일 정보 저장")
    suspend fun saveAttachedFiles(
        @RequestBody attachedFiles: List<AttachedFileCreateCommand>,
        @RequestParam creatorId: String
    ): AttachedFileResponse {
        val attachedFileGroupId = attachedFileUseCase.saveAttachedFiles(attachedFiles, creatorId)
        return AttachedFileResponse(attachedFileGroupId)
    }
}

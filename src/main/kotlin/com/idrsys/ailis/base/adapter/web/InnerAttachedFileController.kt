package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.dto.request.attachedfile.AttachedFileGroupInnerCreateCommand
import com.idrsys.ailis.base.application.dto.response.AttachedFileResponse
import com.idrsys.ailis.base.application.usecase.AttachedFileUseCase
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/inner/attachements")
class InnerAttachedFileController(private val attachedFileUseCase: AttachedFileUseCase) {

    @PostMapping
    suspend fun saveAttachedFiles(
        @RequestBody request: AttachedFileGroupInnerCreateCommand
    ): ResponseEntity<AttachedFileResponse> {
        val attachedFileGroupId = attachedFileUseCase.saveAttachedFiles(request.toGroupCreateCommand(), request.updater)
        return ResponseEntity.ok(AttachedFileResponse(attachedFileGroupId))
    }

    @DeleteMapping("/{id}")
    suspend fun deleteAttachedFile(
        @PathVariable("id") id: String,
        @RequestParam("updater") updater: String
    ) {
        attachedFileUseCase.deleteAttachedFile(id, updater)
    }
}

package com.idrsys.ailis.base.adapter.web

import com.idrsys.ailis.base.application.usecase.AttachedFileUseCase
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/inner/attachements")
@Tag(name = "AttachedFileInnerController", description = "내부용 첨부파일 Controller")
class AttachedFileInnerController(
    private val attachedFileUseCase: AttachedFileUseCase,
) {
    /*
    @DeleteMapping("/by-groupid/{groupId}")
    @Operation(summary = "deleteAttachedFileGroup", description = "내부용 첨부파일그룹 삭제")
    @Parameter(name = "groupId", description = "첨부파일 Group ID", `in` = ParameterIn.PATH)
    suspend fun deleteAttachedFileGroup(@PathVariable("groupId") groupId: String): ResponseEntity<Void> {
        attachedFileUseCase.deleteAttachedFileGroup(groupId)
        return ResponseEntity.noContent().build()
    }*/
}

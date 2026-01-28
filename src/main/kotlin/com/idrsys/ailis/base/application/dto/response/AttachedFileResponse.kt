package com.idrsys.ailis.base.application.dto.response

data class AttachedFileResponse(
    val attachedFileGroupId: String
)

data class AttachedFileGroupResponse(
    val atchFileGrupId: String,
    val files: List<PatientAttachedFileResponse>
)

data class PatientAttachedFileResponse(
    val atchFileId: String,
    val addInfoCd: String
)
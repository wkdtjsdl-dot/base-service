package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.attachedfile.AttachedFileGroupCreateCommand
import com.idrsys.ailis.base.domain.model.AttachedFile

interface AttachedFileUseCase {
    suspend fun getAttachedFile(id: String): AttachedFile

    suspend fun getAttachedFileListByIds(ids: List<String>): List<AttachedFile>

    suspend fun getAttachedFilesByGroupId(groupId: String): List<AttachedFile>

    suspend fun saveAttachedFiles(request: AttachedFileGroupCreateCommand, creator: String): String

    suspend fun deleteAttachedFile(id: String, updater: String)
}

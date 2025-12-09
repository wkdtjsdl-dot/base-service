package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.attachedfile.AttachedFileGroupCreateCommand
import com.idrsys.ailis.base.application.required.repository.AttachedFileCustomRepository
import com.idrsys.ailis.base.application.usecase.AttachedFileUseCase
import com.idrsys.ailis.base.domain.enums.AttachedFileType
import com.idrsys.ailis.base.domain.model.AttachedFile
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.util.*

@Service
@Transactional(readOnly = false)
class AttachedFileService(private val attachedFileRepository: AttachedFileCustomRepository) : AttachedFileUseCase {
    @Transactional(readOnly = true)
    override suspend fun getAttachedFile(id: String): AttachedFile = attachedFileRepository.findById(id) ?: throw IllegalArgumentException("대상파일이 존재하지 않습니다.")

    @Transactional(readOnly = true)
    override suspend fun getAttachedFileListByIds(ids: List<String>): List<AttachedFile> =
        attachedFileRepository.findByIds(ids)

    @Transactional(readOnly = true)
    override suspend fun getAttachedFilesByGroupId(groupId: String): List<AttachedFile> =
        attachedFileRepository.findByAttachedGroupId(groupId)

    override suspend fun saveAttachedFiles(request: AttachedFileGroupCreateCommand, creator: String): String {
        val now = LocalDateTime.now()
//        val newAttachedFileGroupId = UUID.randomUUID().toString()

        // 1. 기존 파일 재사용 (새 그룹 ID로 복사)
        val newAttachedFileGroupId = if (request.attachedFileGroupId.isNullOrBlank()) {
            // 신규 파일그룹 생성
            UUID.randomUUID().toString()
        } else {
            // 기존 파일그룹에 신규 파일들 추가
            val existingFiles = attachedFileRepository.findByAttachedGroupId(request.attachedFileGroupId)

            // 요청된 파일 ID가 모두 존재하는지 검증
            require(existingFiles.size > 0) {
                "존재하지 않는 파일 그룹입니다. 요청: ${request.attachedFileGroupId}"
            }

            request.attachedFileGroupId
        }

        // 2. 새 파일 저장
        request.newFiles.forEach { command ->
            val newFile = AttachedFile(
                attachedFileGroupId = newAttachedFileGroupId,
                fileType = AttachedFileType.valueOf(command.uploadType),
                additionalInfoCd = command.additionalInfoCd,
                filePath = command.filePath,
                fileName = command.realFileName,
                orgFileName = command.orgFileName,
                fileExtension = command.fileExtension,
                fileSize = command.fileSize,
                mimeType = command.mimeType,
                useYn = command.useYn,
                creator = creator,
                createDtime = now,
                updater = creator,
                updateDtime = now
            )
            attachedFileRepository.save(newFile)
        }

        return newAttachedFileGroupId
    }

    override suspend fun deleteAttachedFile(id: String, updater: String) {
        attachedFileRepository.findById(id)
            ?.run {
                val delAttachedFile = this.copy(useYn = false, updater = updater, updateDtime = LocalDateTime.now())
                attachedFileRepository.save(delAttachedFile)
            }
    }
}

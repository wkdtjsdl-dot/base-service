package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.holyYear.HolyYearRegisterCommand
import com.idrsys.ailis.base.application.dto.request.holyYear.HolyYearSearchParam
import com.idrsys.ailis.base.application.dto.request.holyYear.HolyYearUpdateCommand
import com.idrsys.ailis.base.application.dto.response.HolyYearResponse
import com.idrsys.ailis.base.application.required.repository.HolyYearCustomRepository
import com.idrsys.ailis.base.application.usecase.HolyYearUseCase
import com.idrsys.ailis.base.shared.exception.NotFoundException
import com.idrsys.ailis.base.shared.mapper.HolyYearMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = false)
class HolyYearService(
    private val holyYearRepository: HolyYearCustomRepository,
    private val holyYearMapper: HolyYearMapper
) : HolyYearUseCase {

    @Transactional(readOnly = true)
    override fun findAll(param: HolyYearSearchParam): Flow<HolyYearResponse> {
        return holyYearRepository.findAll(param)
            .map { holyYearMapper.toResponse(it) }
    }

    override suspend fun register(command: HolyYearRegisterCommand, userId: String): HolyYearResponse {
        val holyYear = holyYearRepository.register(command, userId)
        return holyYearMapper.toResponse(holyYear)
    }

    override suspend fun update(holyId: Long, command: HolyYearUpdateCommand, userId: String): HolyYearResponse {
        val holyYear = holyYearRepository.update(holyId, command, userId)
            ?: throw NotFoundException("HolyYear($holyId)")
        return holyYearMapper.toResponse(holyYear)
    }

    override suspend fun delete(holyId: Long) {
        holyYearRepository.delete(holyId)
    }
}

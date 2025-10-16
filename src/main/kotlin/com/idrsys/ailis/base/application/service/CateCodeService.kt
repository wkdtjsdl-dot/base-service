package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.category.CateCodeRegisterCommand
import com.idrsys.ailis.base.application.dto.request.category.CateCodeSearchParam
import com.idrsys.ailis.base.application.dto.request.category.CateCodeUpdateCommand
import com.idrsys.ailis.base.application.dto.response.CateCodeResponse
import com.idrsys.ailis.base.application.dto.response.SysCodeResponse
import com.idrsys.ailis.base.application.required.repository.CateCodeCustomRepository
import com.idrsys.ailis.base.application.required.repository.SysCodeCustomRepository
import com.idrsys.ailis.base.application.usecase.CateCodeUseCase
import com.idrsys.ailis.base.domain.model.CateCode
import com.idrsys.ailis.base.shared.exception.AlreadyExistsException
import com.idrsys.ailis.base.shared.exception.NotFoundException
import com.idrsys.ailis.base.shared.mapper.CateCodeMapper
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
class CateCodeService(
    private val cateCodeRepository: CateCodeCustomRepository,
    private val sysCodeRepository: SysCodeCustomRepository,
    private val csyCateCodeMapper: CateCodeMapper
) : CateCodeUseCase {
    override suspend fun searchCateCodes(searchParam: CateCodeSearchParam, pageable: Pageable): Page<CateCodeResponse> {
        return cateCodeRepository.findBySearchParam(searchParam, pageable).map { cate ->
            CateCodeResponse(
                cateCd = cate.cateCd,
                cateNm = cate.cateNm,
                cateCont = cate.cateCont,
                bzDivCd = cate.bzDivCd,
                sortOrder = cate.sortOrder,
                etc1 = cate.etc1,
                etc2 = cate.etc2,
                etc3 = cate.etc3,
                remark = cate.remark,
                useYn = cate.useYn,
                creator = cate.creator,
                createDtime = cate.createDtime,
                updater = cate.updater,
                updateDtime = cate.updateDtime
            )
        }
    }

    override suspend fun registerCateCode(command: CateCodeRegisterCommand, creator: String): CateCodeResponse {
        if (cateCodeRepository.existsById(command.cateCd)) {
            throw AlreadyExistsException("이미 존재하는 ID입니다: ${command.cateCd}")
        }

        val now = LocalDateTime.now()

        val newCateCode = CateCode(
            cateCd = command.cateCd,
            cateNm = command.cateNm,
            cateCont = command.cateCont,
            bzDivCd = command.bzDivCd,
            sortOrder = command.sortOrder,
            etc1 = command.etc1,
            etc2 = command.etc2,
            etc3 = command.etc3,
            remark = command.remark,
            useYn = command.useYn,
            creator = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now
        ).apply { setAsNew() }

        val cateCode = cateCodeRepository.save(newCateCode)

        return csyCateCodeMapper.toResponse(cateCode)
    }

    override suspend fun updateCateCode(cateCd: String, command: CateCodeUpdateCommand, updater: String): CateCodeResponse {
        val cateCode = cateCodeRepository.findById(cateCd) ?: throw NotFoundException(cateCd)

        cateCode.update(command, updater)

        val updateCateCode = cateCodeRepository.save(cateCode)

        return csyCateCodeMapper.toResponse(updateCateCode)
    }

    override suspend fun searchCateSubCodes(cateCd: String, pageable: Pageable): Page<SysCodeResponse> {
        return sysCodeRepository.findByCateCode(cateCd, pageable).map { sys ->
            SysCodeResponse(
                cd = sys.cd,
                cdNm = sys.cdNm,
                cdDesc = sys.cdDesc,
                cateCd= sys.cateCd,
                depth = sys.depth,
                upCd = sys.upCd,
                sortOrder = sys.sortOrder,
                etc1 = sys.etc1,
                etc2 = sys.etc2,
                etc3 = sys.etc3,
                remark = sys.remark,
                useYn = sys.useYn,
                creator = sys.creator,
                createDtime = sys.createDtime,
                updater = sys.updater,
                updateDtime = sys.updateDtime
            )
        }
    }

}
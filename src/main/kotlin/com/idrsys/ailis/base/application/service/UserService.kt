package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.UserRegisterCommand
import com.idrsys.ailis.base.application.dto.request.UserSearchCommand
import com.idrsys.ailis.base.application.usecase.UserUseCase
import com.idrsys.ailis.base.domain.model.User
import com.idrsys.ailis.base.domain.repository.UserCustomRepository
import java.time.ZonedDateTime
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.buffer
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserCustomRepository
) : UserUseCase {

    override suspend fun getUserList(command: UserSearchCommand, pageable: Pageable): Flow<User> {
        return userRepository.findAll(command, pageable)
            .buffer(pageable.pageSize)
    }

    override suspend fun registerUser(command: UserRegisterCommand, creator: String): User {
        if (userRepository.existsById(command.userId)) {
            throw IllegalArgumentException("이미 존재하는 사용자 ID입니다: ${command.userId}")
        }

        val now = ZonedDateTime.now()

        val newUser = User(
            userId = command.userId,
            userNm = command.userNm,
            deptCd = command.deptCd,
            empNo = command.empNo,
            langTypeCd = command.langTypeCd,
            natnCd = command.natnCd,
            userEngNm = command.userEngNm,
            ofpoCd = command.ofpoCd,
            jbpoCd = command.jbpoCd,
            emailAddr = command.emailAddr,
            bzMoblPhno = command.bzMoblPhno,
            moblPhno = command.moblPhno,
            offcTelNo = command.offcTelNo,
            offcExtnTelNo = command.offcExtnTelNo,
            emplDivCd = command.emplDivCd,
            userStat = "ACTIVE",
            pswd = null,
            pswdChngDt = null,
            pswdIntlYn = 'Y',
            loginFailNum = 0,
            lastLoginDtime = null,
            ecnyDt = command.ecnyDt,
            lcnyDt = command.lcnyDt,
            basicRoleCd = command.basicRoleCd,
            addRoleLst = command.addRoleLst,
            remark = command.remark,
            useYn = 'Y',
            delYn = 'N',
            creater = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now
        )

        newUser.isNew = true

        return userRepository.save(newUser)
    }
}

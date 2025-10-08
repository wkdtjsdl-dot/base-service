package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.user.UserRegisterCommand
import com.idrsys.ailis.base.application.dto.request.user.UserSearchParam
import com.idrsys.ailis.base.application.dto.response.UserResponse
import com.idrsys.ailis.base.application.usecase.UserUseCase
import com.idrsys.ailis.base.domain.model.User
import com.idrsys.common.kor2dbc.vo.YNEnum
import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.buffer
import org.springframework.data.domain.Pageable
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional(readOnly = true)
class UserService(
    private val userRepository: UserCustomRepository,
    private val passwordEncoder: PasswordEncoder
) : UserUseCase {

    override suspend fun getUserList(searchParam: UserSearchParam, pageable: Pageable): Flow<UserResponse> {
        return userRepository.findAll(searchParam, pageable)
            .buffer(pageable.pageSize)
    }

    @Transactional(readOnly = false)
    override suspend fun registerUser(command: UserRegisterCommand, creator: String): User {
        if (userRepository.existsById(command.userId)) {
            throw IllegalArgumentException("이미 존재하는 사용자 ID입니다: ${command.userId}")
        }

        val now = LocalDateTime.now()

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
            userStat = command.userStat,
            pswd = passwordEncoder.encode(command.pswd),
            pswdChngDtime = null,
            pswdIntlYn = 'N',
            loginFailNum = 0,
            lastLoginDtime = null,
            ecnyDt = command.ecnyDt,
            lcnyDt = command.lcnyDt,
            basicRoleCd = command.basicRoleCd,
            addRoleLst = command.addRoleLst,
            remark = command.remark,
            loginPossYn = YNEnum.Y,
            useYn = YNEnum.Y,
            creator = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now
        ).apply { setNew() }

        return userRepository.save(newUser)
    }

    @Transactional(readOnly = false)
    override suspend fun incrementLoginFailNum(adminId: String): User =
        userRepository.findById(adminId)?.apply {
            this.incrementLoginFailNum()
            userRepository.save(this)
        } ?: throw IllegalArgumentException("존재하지 않는 사용자 ID입니다: $adminId")

    @Transactional(readOnly = false)
    override suspend fun clearLoginFailNum(adminId: String): User =
        userRepository.findById(adminId)?.apply {
            this.clearLoginFailNum()
            userRepository.save(this)
        } ?: throw IllegalArgumentException("존재하지 않는 사용자 ID입니다: $adminId")
}

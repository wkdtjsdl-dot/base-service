package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.DepartmentRegisterCommand
import com.idrsys.ailis.base.application.dto.request.DepartmentUpdateCommand
import com.idrsys.ailis.base.application.dto.response.DepartmentDetailResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentTreeNode
import com.idrsys.ailis.base.application.dto.response.UserResponse
import com.idrsys.ailis.base.application.usecase.DepartmentUseCase
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.common.kor2dbc.vo.YNEnum
import com.idrsys.ailis.base.application.required.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import org.springframework.stereotype.Service
import java.time.LocalDateTime

import org.springframework.data.domain.Pageable

@Service
class DepartmentService(
    private val departmentRepository: DepartmentCustomRepository,
    private val userRepository: UserCustomRepository
) : DepartmentUseCase {

    override suspend fun findAll(): Flow<DepartmentResponse> {
        val allDepartments = departmentRepository.findAll().toList()
        val departmentsByParent = allDepartments.groupBy { it.upDeptCd }
        val sortedList = mutableListOf<Department>()

        // 메뉴 계층 구조순 나열
        fun addChildren(parentId: String?) {
            val children = departmentsByParent[parentId]?.sortedBy { it.sortOrder }
            children?.forEach { child ->
                sortedList.add(child)
                addChildren(child.deptCd)
            }
        }

        addChildren(null)

        return sortedList.asFlow()
            .map { department ->
                // Map Domain Model to Response DTO
                DepartmentResponse(
                    deptCd = department.deptCd,
                    deptNm = department.deptNm,
                    upDeptCd = department.upDeptCd,
                    deptLvl = department.deptLvl,
                    sortOrder = department.sortOrder
                )
            }
    }

    override suspend fun findAllAsTree(): List<DepartmentTreeNode> {
        val departments = departmentRepository.findAll().toList()
        val departmentsByParent = departments.groupBy { it.upDeptCd }

        fun buildTree(parentId: String?): List<DepartmentTreeNode> {
            val children = departmentsByParent[parentId] ?: return emptyList()
            return children.map { dept ->
                DepartmentTreeNode(
                    key = dept.deptCd,
                    label = dept.deptNm,
                    data = DepartmentDetailResponse(
                        deptCd = dept.deptCd,
                        upDeptCd = dept.upDeptCd,
                        deptNm = dept.deptNm,
                        deptAbbrNm = dept.deptAbbrNm,
                        deptEngNm = dept.deptEngNm,
                        deptEngAbbrNm = dept.deptEngAbbrNm,
                        deptLvl = dept.deptLvl,
                        sortOrder = dept.sortOrder,
                        deptheadId = dept.deptheadId,
                        deptTypeCd = dept.deptTypeCd,
                        locDivCd = dept.locDivCd,
                        deptOpenDt = dept.deptOpenDt,
                        deptCloseDt = dept.deptCloseDt,
                        telNo = dept.telNo,
                        faxNo = dept.faxNo,
                        zipcd = dept.zipcd,
                        addr1 = dept.addr1,
                        addr2 = dept.addr2,
                        useYn = dept.useYn
                    ),
                    children = buildTree(dept.deptCd)
                )
            }
        }

        return buildTree(null)
    }
    
    override suspend fun registerDepartment(command: DepartmentRegisterCommand, creator: String): Department {
        if (departmentRepository.existsById(command.deptCd)) {
            throw IllegalArgumentException("이미 존재하는 부서 ID입니다: ${command.deptCd}")
        }

        val now = LocalDateTime.now()

        val newDepartment = Department(
            deptCd = command.deptCd,
            upDeptCd = command.upDeptCd,
            deptNm = command.deptNm,
            deptLvl = command.deptLvl,
            sortOrder = command.sortOrder,
            deptTypeCd = command.deptTypeCd,
            deptOpenDt = command.deptOpenDt,
            deptAbbrNm = null,
            deptEngNm = null,
            deptEngAbbrNm = null,
            deptheadId = null,
            locDivCd = null,
            deptCloseDt = null,
            telNo = null,
            faxNo = null,
            zipcd = null,
            addr1 = null,
            addr2 = null,
            useYn = YNEnum.Y,
            creator = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now
        ).apply { setAsNew() }

        return departmentRepository.save(newDepartment)
    }

    override suspend fun updateDepartment(departmentId: String, command: DepartmentUpdateCommand, updater: String): Department {
        val department = departmentRepository.findById(departmentId)
            ?: throw NoSuchElementException("부서를 찾을 수 없습니다: $departmentId")

        department.update(command, updater)

        return departmentRepository.save(department)
    }

    override suspend fun findDepartmentById(departmentId: String): DepartmentDetailResponse {
        val department = departmentRepository.findById(departmentId)
            ?: throw NoSuchElementException("부서를 찾을 수 없습니다: $departmentId")

        return DepartmentDetailResponse(
            deptCd = department.deptCd,
            upDeptCd = department.upDeptCd,
            deptNm = department.deptNm,
            deptAbbrNm = department.deptAbbrNm,
            deptEngNm = department.deptEngNm,
            deptEngAbbrNm = department.deptEngAbbrNm,
            deptLvl = department.deptLvl,
            sortOrder = department.sortOrder,
            deptheadId = department.deptheadId,
            deptTypeCd = department.deptTypeCd,
            locDivCd = department.locDivCd,
            deptOpenDt = department.deptOpenDt,
            deptCloseDt = department.deptCloseDt,
            telNo = department.telNo,
            faxNo = department.faxNo,
            zipcd = department.zipcd,
addr1 = department.addr1,
            addr2 = department.addr2,
            useYn = department.useYn
        )
    }

    override suspend fun deleteDepartment(departmentId: String, updater: String) {
        val department = departmentRepository.findById(departmentId)
            ?: throw NoSuchElementException("부서를 찾을 수 없습니다: $departmentId")

        department.delete(updater)

        departmentRepository.save(department)
    }

    override suspend fun getUsersByDepartment(departmentId: String, pageable: Pageable): Flow<UserResponse> {
        return userRepository.findByDeptCd(departmentId, pageable).map { user ->
            UserResponse(
                userId = user.userId,
                userNm = user.userNm,
                deptCd = user.deptCd,
                empNo = user.empNo,
                langTypeCd = user.langTypeCd,
                natnCd = user.natnCd,
                userEngNm = user.userEngNm,
                ofpoCd = user.ofpoCd,
                jbpoCd = user.jbpoCd,
                emailAddr = user.emailAddr,
                bzMoblPhno = user.bzMoblPhno,
                moblPhno = user.moblPhno,
                offcTelNo = user.offcTelNo,
                emplDivCd = user.emplDivCd,
                userStat = user.userStat,
                lastLoginDtime = user.lastLoginDtime,
                ecnyDt = user.ecnyDt,
                lcnyDt = user.lcnyDt,
                basicRoleCd = user.basicRoleCd,
                addRoleLst = user.addRoleLst,
                remark = user.remark,
                loginPossYn = user.loginPossYn,
                useYn = user.useYn
            )
        }
    }
}

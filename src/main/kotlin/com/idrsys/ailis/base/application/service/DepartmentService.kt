package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.department.DepartmentRegisterCommand
import com.idrsys.ailis.base.application.dto.request.department.DepartmentSearchParam
import com.idrsys.ailis.base.application.dto.request.department.DepartmentUpdateCommand
import com.idrsys.ailis.base.application.dto.request.user.UserSearchParam
import com.idrsys.ailis.base.application.dto.response.DepartmentDetailResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentListResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentTreeResponse
import com.idrsys.ailis.base.application.dto.response.UserResponse
import com.idrsys.ailis.base.application.usecase.DepartmentUseCase
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.application.required.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import com.idrsys.ailis.base.shared.exception.DepartmentNotFoundException
import com.idrsys.ailis.base.shared.exception.DuplicateDepartmentException
import com.idrsys.ailis.base.shared.mapper.UserMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.flatMapMerge
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class DepartmentService(
    private val departmentRepository: DepartmentCustomRepository,
    private val userRepository: UserCustomRepository,
    private val userMapper: UserMapper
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

    override suspend fun findAllAsTree(param: DepartmentSearchParam, sort: Sort): List<DepartmentTreeResponse> {
        val departments = departmentRepository.findForTree(param, sort).toList()
        val departmentsByParent = departments.groupBy { it.upDeptCd }

        fun buildTree(parentId: String?): List<DepartmentTreeResponse> {
            val children = departmentsByParent[parentId] ?: return emptyList()
            return children.map { dept ->
                DepartmentTreeResponse(
                    deptCd = dept.deptCd,
                    deptNm = dept.deptNm,
                    useYn = dept.useYn,
                    sortOrder = dept.sortOrder,
                    deptLvl = dept.deptLvl,
                    children = buildTree(dept.deptCd)
                )
            }
        }

        return buildTree(null)
    }

    override fun searchDepartments(param: DepartmentSearchParam): Flow<DepartmentListResponse> {
        return departmentRepository.findBy(param).flatMapMerge { dept ->
            flow {
                val deptHeadNm = dept.deptheadId?.let {
                    userRepository.findById(it)?.userNm
                }
                emit(DepartmentListResponse(
                    deptCd = dept.deptCd,
                    deptNm = dept.deptNm,
                    deptHeadNm = deptHeadNm,
                    useYn = dept.useYn
                ))
            }
        }
    }

    override suspend fun registerDepartment(command: DepartmentRegisterCommand, creator: String): Department {
        if (departmentRepository.existsById(command.deptCd)) {
            throw DuplicateDepartmentException("이미 존재하는 부서 ID입니다: ${command.deptCd}")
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
            useYn = true,
            creator = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now
        ).apply { setAsNew() }

        return departmentRepository.save(newDepartment)
    }

    override suspend fun updateDepartment(departmentId: String, command: DepartmentUpdateCommand, updater: String): Department {
        val department = departmentRepository.findById(departmentId)
            ?: throw DepartmentNotFoundException("부서를 찾을 수 없습니다: $departmentId")

        department.update(command, updater)

        return departmentRepository.save(department)
    }

    override suspend fun findDepartmentById(departmentId: String): DepartmentDetailResponse {
        val department = departmentRepository.findById(departmentId)
            ?: throw DepartmentNotFoundException("부서를 찾을 수 없습니다: $departmentId")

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
            ?: throw DepartmentNotFoundException("부서를 찾을 수 없습니다: $departmentId")

        department.delete(updater)

        departmentRepository.save(department)
    }

    override suspend fun getUsersByDepartment(departmentId: String, pageable: Pageable): Page<UserResponse> {
        val allDepartments = departmentRepository.findAll().toList()
        val departmentsByParent = allDepartments.groupBy { it.upDeptCd }

        val descendantIds = mutableListOf<String>()
        fun findDescendantIds(parentId: String) {
            departmentsByParent[parentId]?.forEach { child ->
                descendantIds.add(child.deptCd)
                findDescendantIds(child.deptCd)
            }
        }

        findDescendantIds(departmentId)
        val departmentIds = descendantIds + departmentId

        val searchParam = UserSearchParam(deptCds = departmentIds)
        val users = userRepository.findUsers(searchParam, pageable)
        val total = userRepository.countUsers(searchParam)

        val responses = users.map(userMapper::toResponse)

        return PageImpl(responses, pageable, total)
    }
}

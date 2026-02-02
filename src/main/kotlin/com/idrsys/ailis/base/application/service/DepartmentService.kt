package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.application.dto.request.department.DepartmentAutoSearchParam
import com.idrsys.ailis.base.application.dto.request.department.DepartmentRegisterCommand
import com.idrsys.ailis.base.application.dto.request.department.DepartmentSearchParam
import com.idrsys.ailis.base.application.dto.request.department.DepartmentSimpleSearchParam
import com.idrsys.ailis.base.application.dto.request.department.DepartmentUpdateCommand
import com.idrsys.ailis.base.application.dto.request.user.UserSearchParam
import com.idrsys.ailis.base.application.dto.response.DepartmentDetailResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentListResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentListSimpleResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.application.dto.response.DepartmentTreeResponse
import com.idrsys.ailis.base.application.dto.response.DeptAutoCompleteResponse
import com.idrsys.ailis.base.application.dto.response.UserResponse
import com.idrsys.ailis.base.application.usecase.DepartmentUseCase
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.application.required.repository.DepartmentCustomRepository
import com.idrsys.ailis.base.application.required.repository.UserCustomRepository
import com.idrsys.ailis.base.shared.exception.DepartmentNotFoundException
import com.idrsys.ailis.base.shared.exception.DuplicateDepartmentException
import com.idrsys.ailis.base.shared.mapper.DepartmentMapper
import com.idrsys.ailis.base.shared.mapper.UserMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional(readOnly = false)
class DepartmentService(
    private val departmentRepository: DepartmentCustomRepository,
    private val userRepository: UserCustomRepository,
    private val userMapper: UserMapper,
    private val departmentMapper: DepartmentMapper
) : DepartmentUseCase {

    @Transactional(readOnly = true)
    override suspend fun findAll(): Flow<DepartmentResponse> {
        return departmentRepository.findAll().map(departmentMapper::toResponse)
    }

    @Transactional(readOnly = true)
    override suspend fun findAllAsTree(): List<DepartmentTreeResponse> {
        val departments = departmentRepository.findForTree().toList()
        val departmentsByParent = departments.groupBy { if (it.upDeptCd.isNullOrBlank()) null else it.upDeptCd }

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

    @Transactional(readOnly = true)
    override suspend fun searchDepartments(param: DepartmentSearchParam): Flow<DepartmentListResponse> {
        // 1. 부서조회
        val departments = departmentRepository.findBy(param).toList()

        // 2. 부서 소속된 userId 목록 조회
        val userIds = departments.mapNotNull { it.deptheadId }.distinct()

        // 3. 수집된 userId in 절 조회
        val userNameById = if (userIds.isNotEmpty()) {
            userRepository.findAllByIdIn(userIds)
                .toList()
                .associate { it.userId to it.userNm }
        } else {
            emptyMap()
        }

        // 4. userId 이름으로 치환
        return flow {
            departments.forEach { dept ->
                emit(DepartmentListResponse(
                    deptCd = dept.deptCd,
                    deptNm = dept.deptNm,
                    deptHeadNm = dept.deptheadId?.let { userNameById[it] },
                    useYn = dept.useYn,
                    deptTypeCd = dept.deptTypeCd,
                    branchBcd = dept.branchBcd
                ))
            }
        }
    }

    override suspend fun registerDepartment(command: DepartmentRegisterCommand, creator: String): Department {
        if (departmentRepository.existsById(command.deptCd)) {
            throw DuplicateDepartmentException("이미 존재하는 부서 ID입니다: ${command.deptCd}")
        }

        val newDepartment = departmentMapper.toDomain(command, creator, LocalDateTime.now()).apply { setAsNew() }

        return departmentRepository.save(newDepartment)
    }

    override suspend fun updateDepartment(departmentId: String, command: DepartmentUpdateCommand, updater: String): Department {
        val department = departmentRepository.findById(departmentId)
            ?: throw DepartmentNotFoundException("부서를 찾을 수 없습니다: $departmentId")

        department.update(command, updater)

        return departmentRepository.save(department)
    }

    @Transactional(readOnly = true)
    override suspend fun findDepartmentById(departmentId: String): DepartmentDetailResponse {
        val department = departmentRepository.findById(departmentId)
            ?: throw DepartmentNotFoundException("부서를 찾을 수 없습니다: $departmentId")

        return departmentMapper.toDetailResponse(department)
    }

    @Transactional(readOnly = true)
    override fun findAllDepartmentsByDeptTypeCd(deptTypeCd: String): Flow<DepartmentDetailResponse> {
        return departmentRepository.findByDeptTypeCd(deptTypeCd)
            .map { departmentMapper.toDetailResponse(it) }
    }

    override suspend fun deleteDepartment(departmentId: String, updater: String) {
        val department = departmentRepository.findById(departmentId)
            ?: throw DepartmentNotFoundException("부서를 찾을 수 없습니다: $departmentId")

        department.delete(updater)

        departmentRepository.save(department)
    }

    @Transactional(readOnly = true)
    override suspend fun getUsersByDepartment(departmentId: String, param: UserSearchParam, pageable: Pageable): Page<UserResponse> {
        // TODO: 부서가 수천개 많아지게 된다면 로직 수정 필요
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
        val allDeptIds = descendantIds + departmentId

        val finalSearchParam = param.copy(deptCds = (param.deptCds ?: emptyList()) + allDeptIds)

        val actualPageable = if (pageable.isUnpaged || pageable.pageSize == Integer.MAX_VALUE) {
            Pageable.unpaged()
        } else {
            pageable
        }

        if (actualPageable.isUnpaged) {
            val usersFlow = userRepository.findUsersWithDept(finalSearchParam, actualPageable)
            val usersList = usersFlow.map { (user, dept) ->
                val deptResponse = dept?.let(departmentMapper::toDetailResponse)
                userMapper.toResponse(user).copy(dept = deptResponse)
            }.toList()
            return PageImpl(usersList, Pageable.unpaged(), usersList.size.toLong())
        } else {
            val users = userRepository.findUsersWithDept(finalSearchParam, actualPageable)

            val total = userRepository.countUsers(finalSearchParam)

            val responses = users.map { (user, dept) ->
                val deptResponse = dept?.let(departmentMapper::toDetailResponse)
                userMapper.toResponse(user).copy(dept = deptResponse)
            }.toList()

            return PageImpl(responses, actualPageable, total)
        }
    }

    @Transactional(readOnly = true)
    override suspend fun getSimpleDepartments(param: DepartmentSimpleSearchParam): Flow<DepartmentListSimpleResponse> {
        val departments = departmentRepository.findBy(param)
        return departments.map { departmentMapper.toSimpleResponse(it) }
    }

    @Transactional(readOnly = true)
    override suspend fun findDepartmentsByDeptCds(deptCds: List<String>): List<DepartmentDetailResponse> {
        if (deptCds.isEmpty()) return emptyList()
        return departmentRepository.findAllByIdIn(deptCds)
            .map { departmentMapper.toDetailResponse(it) }
            .toList()
    }

    @Transactional(readOnly = true)
    override suspend fun getTestDepartmentAutoComplete(keyword: String): List<DeptAutoCompleteResponse> {
        val params = DepartmentAutoSearchParam(
            deptTypeCd = "DT_TS",
            deptLvls = listOf<Int>(3, 4),
            keyword = keyword
        )
        return departmentRepository.findByKeywordForAutoComplete(params)
    }
}

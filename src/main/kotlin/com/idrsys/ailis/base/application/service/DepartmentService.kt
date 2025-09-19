package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.adapter.repository.DepartmentDataRepository
import com.idrsys.ailis.base.application.dto.request.DepartmentRegisterCommand
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.application.usecase.DepartmentUseCase
import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.domain.repository.DepartmentCustomRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import org.springframework.stereotype.Service
import java.time.OffsetDateTime
import java.time.ZonedDateTime

@Service
class DepartmentService(
    private val departmentRepository: DepartmentCustomRepository
) : DepartmentUseCase {

    override suspend fun findAll(): Flow<DepartmentResponse> {
        val allDepartments = departmentRepository.findAll().toList()
        val departmentsByParent = allDepartments.groupBy { it.upDeptCd }
        val sortedList = mutableListOf<Department>()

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
                    upDeptCd = department.upDeptCd
                )
            }
    }

    override suspend fun registerDepartment(command: DepartmentRegisterCommand, creator: String): Department {
        if (departmentRepository.existsById(command.deptCd)) {
            throw IllegalArgumentException("이미 존재하는 부서 ID입니다: ${command.deptCd}")
        }

        val now = ZonedDateTime.now()
        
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
            useYn = "Y",
            delYn = "N",
            creater = creator,
            createDtime = now,
            updater = creator,
            updateDtime = now
        )

        newDepartment.isNew = true

        return departmentRepository.save(newDepartment)

    }
}
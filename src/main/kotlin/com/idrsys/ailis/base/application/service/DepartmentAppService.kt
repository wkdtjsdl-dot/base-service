package com.idrsys.ailis.base.application.service

import com.idrsys.ailis.base.adapter.repository.DepartmentDataRepository
import com.idrsys.ailis.base.application.dto.request.DepartmentCreateRequest
import com.idrsys.ailis.base.application.dto.response.DepartmentResponse
import com.idrsys.ailis.base.application.usecase.DepartmentsUseCase
import com.idrsys.ailis.base.domain.model.Department
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.springframework.stereotype.Service
import reactor.core.publisher.Mono
import java.time.OffsetDateTime

@Service
class DepartmentAppService(
    private val departmentRepository: DepartmentDataRepository
) : DepartmentsUseCase {

    override fun findAll(): Flow<DepartmentResponse> {
        return departmentRepository.findAll()
            .map { department ->
                // Map Domain Model to Response DTO
                DepartmentResponse(
                    deptCd = department.deptCd,
                    deptNm = department.deptNm,
                    upDeptCd = department.upDeptCd
                )
            }
    }

    override fun create(request: DepartmentCreateRequest): Mono<DepartmentResponse> {
        // Map Request DTO to Domain Model
        val department = Department(
            deptCd = request.deptCd,
            upDeptCd = request.upDeptCd,
            deptNm = request.deptNm,
            deptLvl = request.deptLvl,
            sortOrder = request.sortOrder,
            deptTypeCd = request.deptTypeCd,
            deptOpenDt = request.deptOpenDt, // Correct: Direct assignment
            // Default values for fields not in request or handled by DB
            deptAbbrNm = null,
            deptEngNm = null,
            deptEngAbbrNm = null,
            deptheadId = null,
            locDivCd = null,
            deptCloseDt = null, // Correct: Should be null on creation
            telNo = null,
            faxNo = null,
            zipcd = null,
            addr1 = null,
            addr2 = null,
            useYn = "Y",
            delYn = "N",
            creater = "SYSTEM",
            createDtime = OffsetDateTime.now(),
            updater = "SYSTEM",
            updateDtime = OffsetDateTime.now()
        )

        return departmentRepository.save(department)
            .map { savedDepartment ->
                // Map saved Domain Model to Response DTO
                DepartmentResponse(
                    deptCd = savedDepartment.deptCd,
                    deptNm = savedDepartment.deptNm,
                    upDeptCd = savedDepartment.upDeptCd
                )
            }
    }
}
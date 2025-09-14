package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.Department
import kotlinx.coroutines.flow.Flow
import org.springframework.data.repository.Repository

interface DepartmentRepository : Repository<Department, String> {
    
    suspend fun save(department: Department): Department
    
    suspend fun findById(deptCd: String): Department?
    
    fun findAll(): Flow<Department>
    
    suspend fun deleteById(deptCd: String)
    
    suspend fun existsById(deptCd: String): Boolean
    
    fun findByDeptTypeCd(deptTypeCd: String): Flow<Department>
    
    fun findByUpDeptCd(upDeptCd: String): Flow<Department>
    
    fun findByDeptNm(deptNm: String): Flow<Department>
    
    fun findByDeptLvl(deptLvl: Int): Flow<Department>
    
    suspend fun existsByDeptCd(deptCd: String): Boolean
}
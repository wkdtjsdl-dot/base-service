package com.idrsys.ailis.base.domain.repository

import com.idrsys.ailis.base.domain.model.Department

interface DepartmentCustomRepository {

    suspend fun save(department: Department): Department

    suspend fun findById(deptCd: String): Department?
}

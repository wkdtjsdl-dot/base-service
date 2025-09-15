package com.idrsys.ailis.base.adapter.repository

import com.idrsys.ailis.base.domain.model.Department
import com.idrsys.ailis.base.domain.repository.DepartmentCustomRepository
import org.springframework.data.repository.Repository

@org.springframework.stereotype.Repository
interface DepartmentDataRepository : Repository<Department, String>, DepartmentCustomRepository

package com.idrsys.ailis.base.application.usecase

import com.idrsys.ailis.base.application.dto.request.ResourceCreateCommand
import com.idrsys.ailis.base.domain.model.Resource
import com.idrsys.ailis.base.shared.vo.AuthenticationAdmin

interface ResourceCreateUseCase {
    suspend fun createResource(resource: ResourceCreateCommand, authUser: AuthenticationAdmin): Resource
}

package com.idrsys.ailis.base.application.dto.response

import com.fasterxml.jackson.annotation.JsonInclude

@JsonInclude(JsonInclude.Include.NON_EMPTY)
data class DepartmentTreeNode(
    val key: String,
    val label: String,
    val data: DepartmentDetailResponse,
    var children: List<DepartmentTreeNode> = mutableListOf()
)

package com.idrsys.ailis.base.application.required.repository


interface ApprovalLineUserCustomRepository {
  suspend fun findByJbpoCdAndDeptCd(jbpoCd: String, dept: String): String?
}
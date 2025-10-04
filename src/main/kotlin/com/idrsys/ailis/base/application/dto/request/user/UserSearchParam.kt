package com.idrsys.ailis.base.application.dto.request.user

import com.idrsys.common.kor2dbc.vo.YNEnum

data class UserSearchParam(
    val keyword: String? = null,
    val searchType: SearchType = SearchType.ALL,
    val useYn: YNEnum? = YNEnum.Y
) {
    enum class SearchType {
        ALL,        // 전체 검색 (이름, 이메일, 부서코드)
        USER_NAME,  // 사용자명
        EMAIL,      // 이메일
        DEPT_CODE   // 부서코드
    }
}

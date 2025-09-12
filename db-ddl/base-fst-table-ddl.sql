-- 리소스
CREATE TABLE base_scm.csy_resource (
                                       resource_id      BIGSERIAL          NOT NULL COMMENT '리소스아이디', -- 리소스아이디
                                       resource_nm      VARCHAR(100)       NOT NULL COMMENT '리소스명', -- 리소스명
                                       resource_type_cd VARCHAR(50)        NOT NULL COMMENT '리소스유형코드', -- 리소스유형코드
                                       path             VARCHAR(1000)      NOT NULL COMMENT '경로', -- 경로
                                       selector         VARCHAR(1000)      NULL     COMMENT '선택자', -- 선택자
                                       method           VARCHAR(50)        NULL     COMMENT '메소드', -- 메소드
                                       auth_cd          VARCHAR(50)        NOT NULL COMMENT '권한코드', -- 권한코드
                                       use_yn           CHAR(1)            NOT NULL DEFAULT 'Y' COMMENT '사용여부', -- 사용여부
                                       del_yn           CHAR(1)            NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                       creater          VARCHAR(50)        NOT NULL COMMENT '생성자', -- 생성자
                                       create_dtime     TIMESTAMPTZ        NOT NULL COMMENT '생성일시', -- 생성일시
                                       updater          VARCHAR(50)        NOT NULL COMMENT '수정자', -- 수정자
                                       update_dtime     TIMESTAMPTZ        NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '리소스';

-- 리소스
ALTER TABLE base_scm.csy_resource
    ADD CONSTRAINT PK_csy_resource -- 리소스 기본키
        PRIMARY KEY (
                     resource_id -- 리소스아이디
            );

-- 역할별권한코드맵핑
CREATE TABLE base_scm.csy_role_auth_mpg (
                                               role_auth_mpg_id  BIGSERIAL     NOT NULL COMMENT '권한맵핑아이디', -- 권한맵핑아이디
                                               role_cd           VARCHAR(50)   NOT NULL COMMENT '권한그룹코드', -- 권한그룹코드
                                               role_div_cd       VARCHAR(50)   NULL     COMMENT '권한그룹구문코드 ', -- 권한그룹구분코드
                                               role_type_cd      VARCHAR(50)   NOT NULL COMMENT '권한그룹유형코드 - 기본역할,추가역할', -- 권한그룹유형코드
                                               auth_cd_lst       VARCHAR(1000) NULL     COMMENT '권한코드목록', -- 권한코드목록
                                               creater           VARCHAR(50)   NOT NULL COMMENT '생성자', -- 생성자
                                               create_dtime      TIMESTAMPTZ   NOT NULL COMMENT '생성일시', -- 생성일시
                                               updater           VARCHAR(50)   NOT NULL COMMENT '수정자', -- 수정자
                                               update_dtime      TIMESTAMPTZ   NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '역할별권한코드맵핑';

-- 역할별권한코드맵핑
ALTER TABLE base_scm.csy_role_auth_mpg
    ADD CONSTRAINT PK_csy_role_auth_mpg -- 역할별권한코드맵핑 기본키
        PRIMARY KEY (
                     role_auth_mpg_id -- 권한맵핑아이디
            );

-- 부서
CREATE TABLE base_scm.cco_dept (
                                    dept_cd          VARCHAR(50)  NOT NULL COMMENT '부서코드', -- 부서코드
                                    up_dept_cd       VARCHAR(50)  NOT NULL COMMENT '현재 부서의 상위부서 연결을 위한 코드', -- 상위부서코드
                                    dept_nm          VARCHAR(200) NOT NULL COMMENT '부서명', -- 부서명
                                    dept_abbr_nm     VARCHAR(200) NULL     COMMENT '부서약어명', -- 부서약어명
                                    dept_eng_nm      VARCHAR(200) NULL     COMMENT '부서 영문명', -- 부서영문명
                                    dept_eng_abbr_nm VARCHAR(200) NULL     COMMENT '부서영문 약어명', -- 부서영문약어명
                                    dept_lvl         INT          NOT NULL COMMENT '부서를 Tree로 표기하기 위한 부서 레벨', -- 부서레벨
                                    sort_order       INT          NOT NULL COMMENT '정렬순서 ', -- 정렬순서
                                    depthead_id      VARCHAR(50)  NULL     COMMENT '부서장의 사용자아이디', -- 부서장아이디
                                    dept_type_cd     VARCHAR(50)  NOT NULL COMMENT '부서유형코드 - 검사/영업/외부', -- 부서유형코드
                                    loc_div_cd       VARCHAR(50)  NULL     COMMENT '지역구분코드 ', -- 지역구분코드
                                    dept_open_dt     DATE         NOT NULL COMMENT '부서개설일자 ', -- 부서개설일자
                                    dept_close_dt    DATE         NULL     COMMENT '부서폐쇄일자 ', -- 부서폐쇄일자
                                    tel_no           VARCHAR(50)  NULL     COMMENT '전화번호', -- 전화번호
                                    fax_no           VARCHAR(50)  NULL     COMMENT '팩스번호', -- 팩스번호
                                    zipcd            VARCHAR(10)  NULL     COMMENT '우편번호', -- 우편번호
                                    addr1            VARCHAR(500) NULL     COMMENT '주소1', -- 주소1
                                    addr2            VARCHAR(500) NULL     COMMENT '주소2', -- 주소2
                                    use_yn           CHAR(1)      NOT NULL DEFAULT 'Y' COMMENT '사용여부', -- 사용여부
                                    del_yn           CHAR(1)      NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                    creater          VARCHAR(50)  NOT NULL COMMENT '생성자', -- 생성자
                                    create_dtime     TIMESTAMPTZ  NOT NULL COMMENT '생성일시', -- 생성일시
                                    updater          VARCHAR(50)  NOT NULL COMMENT '수정자', -- 수정자
                                    update_dtime     TIMESTAMPTZ  NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '부서 마스터 테이블';

-- 부서
ALTER TABLE base_scm.cco_dept
    ADD CONSTRAINT PK_cco_dept -- 부서 기본키
        PRIMARY KEY (
                     dept_cd -- 부서코드
            );

-- T_DEPT_IDX02
CREATE INDEX T_DEPT_IDX02
    ON LIS_ADMIN.cco_dept( -- 부서
                          dept_type_cd ASC -- 부서유형코드
        );

-- T_DEPT_IDX03
CREATE INDEX T_DEPT_IDX03
    ON LIS_ADMIN.cco_dept( -- 부서
        );

-- T_DEPT_IDX01
CREATE INDEX T_DEPT_IDX01
    ON LIS_ADMIN.cco_dept( -- 부서
                          up_dept_cd ASC -- 상위부서코드
        );

-- 사용자
CREATE TABLE base_scm.cco_user (
                                    user_id          VARCHAR(50)        NOT NULL COMMENT '사용자아이디', -- 사용자아이디
                                    user_nm          VARCHAR(100)       NOT NULL COMMENT '사용자명', -- 사용자명
                                    dept_cd          VARCHAR(50)        NULL     COMMENT '부서코드', -- 부서코드
                                    emp_no           VARCHAR(50)        NULL     COMMENT '사번', -- 사번
                                    lang_type_cd     VARCHAR(50)        NULL     COMMENT '사용자의 언어유형 (예 : 한국이름의 경우 KR)', -- 언어유형코드
                                    natn_cd          VARCHAR(50)        NULL     COMMENT '사용자의 국가', -- 국가코드
                                    user_eng_nm      VARCHAR(100)       NULL     COMMENT '영문이름', -- 사용자영문명
                                    ofpo_cd          VARCHAR(50)        NULL     COMMENT '직급코드', -- 직급코드
                                    jbpo_cd          VARCHAR(50)        NULL     COMMENT '직책코드', -- 직책코드
                                    email_addr       VARCHAR(100)       NULL     COMMENT '이메일주소', -- 이메일주소
                                    bz_mobl_phno     VARCHAR(50)        NULL     COMMENT '업무용휴대폰번호', -- 업무모바일휴대폰번호
                                    mobl_phno        VARCHAR(50)        NULL     COMMENT '휴대폰번호', -- 모바일휴대폰번호
                                    offc_tel_no      VARCHAR(50)        NULL     COMMENT '사무실전화번호', -- 사무실전화번호
                                    offc_extn_tel_no VARCHAR(4)         NULL     COMMENT '사무실내선번호', -- 사무실내선전화번호
                                    empl_div_cd      VARCHAR(50)        NOT NULL COMMENT '직원구분코드 : 정직원,계약직,외부직원', -- 직원구분코드
                                    user_stat        VARCHAR(50)        NOT NULL COMMENT '사용자 상태 : 임시, 재직, 휴직, 퇴직', -- 사용자상태
                                    pswd             VARCHAR(100)       NULL     COMMENT '사용자의 비밀번호', -- 패스워드
                                    pswd_chng_dt     TIMESTAMPTZ        NULL     COMMENT '비밀번호 변경한 일시', -- 패스워드변경일자
                                    pswd_intl_yn     CHAR(1)            NOT NULL COMMENT '비밀번호의 초기화 여부 디폴트 ''N''', -- 패스워드초기화여부
                                    login_fail_num   INT                NOT NULL COMMENT '로그인실패횟수', -- 로그인실패횟수
                                    last_login_dtime TIMESTAMPTZ        NULL     COMMENT '마지막로그인일시', -- 마지막로그인일시
                                    ecny_dt          DATE               NOT NULL COMMENT '입사일자', -- 입사일자
                                    lcny_dt          DATE               NULL     COMMENT '퇴사일자', -- 퇴사일자
                                    basic_role_cd    VARCHAR(50)        NULL     COMMENT '기본역할코드', -- 기본역할코드
                                    add_role_lst     VARCHAR(500)       NULL     COMMENT '추가역할목록', -- 추가역할목록
                                    remark           VARCHAR(2000)      NULL     COMMENT '비고', -- 비고
                                    use_yn           CHAR(1)            NOT NULL DEFAULT 'Y' COMMENT '사용여부', -- 사용여부
                                    del_yn           CHAR(1)            NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                    creater          VARCHAR(50)        NOT NULL COMMENT '생성자', -- 생성자
                                    create_dtime     TIMESTAMPTZ        NOT NULL COMMENT '생성일시', -- 생성일시
                                    updater          VARCHAR(50)        NOT NULL COMMENT '수정자', -- 수정자
                                    update_dtime     TIMESTAMPTZ        NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '사용자 마스터 테이블';

-- 사용자
ALTER TABLE base_scm.cco_user
    ADD CONSTRAINT PK_cco_user -- 사용자 기본키
        PRIMARY KEY (
                     user_id -- 사용자아이디
            );

-- T_USER_IDX01
CREATE INDEX T_USER_IDX01
    ON LIS_ADMIN.cco_user( -- 사용자
                          email_addr ASC -- 이메일주소
        );

-- T_USER_IDX02
CREATE INDEX T_USER_IDX02
    ON LIS_ADMIN.cco_user( -- 사용자
                          dept_cd ASC -- 부서코드
        );

-- T_USER_IDX03
CREATE INDEX T_USER_IDX03
    ON LIS_ADMIN.cco_user( -- 사용자
                          user_nm ASC -- 사용자명
        );

-- T_USER_IDX04
CREATE INDEX T_USER_IDX04
    ON LIS_ADMIN.cco_user( -- 사용자
        );

-- 로그인로그
CREATE TABLE base_scm.csy_login_log (
                                         login_log_id   BIGSERIAL    NOT NULL COMMENT '로그인로그아이디', -- 로그인로그아이디
                                         user_id        VARCHAR(50)  NOT NULL COMMENT '사용자아이디 ', -- 사용자아이디
                                         dept_nm        VARCHAR(200) NULL     COMMENT '로그인한 사용자의 부서명 ', -- 부서명
                                         user_nm        VARCHAR(100) NULL     COMMENT '로그인한 사용자명 ', -- 사용자명
                                         access_ip_addr VARCHAR(50)  NULL     COMMENT '접속자의 IP주소 ', -- 접근아이피주소
                                         mac_addr       VARCHAR(50)  NULL     COMMENT '접속자의 MAC 주소 ', -- MAC주소
                                         login_dtime    TIMESTAMPTZ  NULL     COMMENT '로그인일시', -- 로그인일시
                                         logout_dtime   TIMESTAMPTZ  NULL     COMMENT '로그아웃일시', -- 로그아웃일시
                                         creater        VARCHAR(50)  NOT NULL COMMENT '생성자', -- 생성자
                                         create_dtime   TIMESTAMPTZ  NOT NULL COMMENT '생성일시', -- 생성일시
                                         updater        VARCHAR(50)  NOT NULL COMMENT '수정자', -- 수정자
                                         update_dtime   TIMESTAMPTZ  NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '사용자의 로그인 로그 이력 관리 ';

-- 로그인로그
ALTER TABLE base_scm.csy_login_log
    ADD CONSTRAINT PK_T_LOGN_LOG -- 로그인로그 기본키
        PRIMARY KEY (
                     login_log_id -- 로그인로그아이디
            );




-- 사용자
ALTER TABLE base_scm.cco_user
    ADD CONSTRAINT FK_cco_dept_TO_cco_user -- 부서 -> 사용자
        FOREIGN KEY (
                     dept_cd -- 부서코드
            )
            REFERENCES base_scm.cco_dept ( -- 부서
                                           dept_cd -- 부서코드
                );

-- 부서
ALTER TABLE base_scm.cco_dept
    ADD CONSTRAINT FK_cco_dept_TO_cco_dept -- 부서 -> 부서
        FOREIGN KEY (
                     up_dept_cd -- 상위부서코드
            )
            REFERENCES base_scm.cco_dept ( -- 부서
                                           dept_cd -- 부서코드
                );

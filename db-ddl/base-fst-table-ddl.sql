-- 리소스 테이블
CREATE TABLE base_scm.csy_resource (
                                       resource_id      BIGSERIAL          NOT NULL,
                                       resource_nm      VARCHAR(100)       NOT NULL,
                                       resource_type_cd VARCHAR(50)        NOT NULL,
                                       path             VARCHAR(1000)      NOT NULL,
                                       depth            INTEGER            NULL,
                                       selector         VARCHAR(1000)      NULL,
                                       method           VARCHAR(50)        NULL,
                                       auth_cd          VARCHAR(50)        NOT NULL,
                                       use_yn           CHAR(1)            NOT NULL DEFAULT 'Y',
                                       del_yn           CHAR(1)            NOT NULL DEFAULT 'N',
                                       creater          VARCHAR(50)        NOT NULL,
                                       create_dtime     TIMESTAMPTZ        NOT NULL,
                                       updater          VARCHAR(50)        NOT NULL,
                                       update_dtime     TIMESTAMPTZ        NOT NULL
);

-- 리소스 테이블 컬럼 설명
COMMENT ON TABLE base_scm.csy_resource IS '리소스';
COMMENT ON COLUMN base_scm.csy_resource.resource_id IS '리소스아이디';
COMMENT ON COLUMN base_scm.csy_resource.resource_nm IS '리소스명';
COMMENT ON COLUMN base_scm.csy_resource.resource_type_cd IS '리소스유형코드';
COMMENT ON COLUMN base_scm.csy_resource.path IS '경로';
COMMENT ON COLUMN base_scm.csy_resource.depth IS '경로 depth';
COMMENT ON COLUMN base_scm.csy_resource.selector IS '선택자';
COMMENT ON COLUMN base_scm.csy_resource.method IS '메소드';
COMMENT ON COLUMN base_scm.csy_resource.auth_cd IS '권한코드';
COMMENT ON COLUMN base_scm.csy_resource.use_yn IS '사용여부';
COMMENT ON COLUMN base_scm.csy_resource.del_yn IS '삭제여부';
COMMENT ON COLUMN base_scm.csy_resource.creater IS '생성자';
COMMENT ON COLUMN base_scm.csy_resource.create_dtime IS '생성일시';
COMMENT ON COLUMN base_scm.csy_resource.updater IS '수정자';
COMMENT ON COLUMN base_scm.csy_resource.update_dtime IS '수정일시';

-- 리소스 기본키
ALTER TABLE base_scm.csy_resource
    ADD CONSTRAINT PK_csy_resource
        PRIMARY KEY (resource_id);

-- 역할별권한코드맵핑 테이블
CREATE TABLE base_scm.csy_role_auth_mpg (
                                            role_auth_mpg_id  BIGSERIAL     NOT NULL,
                                            role_cd           VARCHAR(50)   NOT NULL,
                                            role_div_cd       VARCHAR(50)   NULL,
                                            role_type_cd      VARCHAR(50)   NOT NULL,
                                            auth_cd_lst       VARCHAR(1000) NULL,
                                            creater           VARCHAR(50)   NOT NULL,
                                            create_dtime      TIMESTAMPTZ   NOT NULL,
                                            updater           VARCHAR(50)   NOT NULL,
                                            update_dtime      TIMESTAMPTZ   NOT NULL
);

-- 역할별권한코드맵핑 테이블 컬럼 설명
COMMENT ON TABLE base_scm.csy_role_auth_mpg IS '역할별권한코드맵핑';
COMMENT ON COLUMN base_scm.csy_role_auth_mpg.role_auth_mpg_id IS '권한맵핑아이디';
COMMENT ON COLUMN base_scm.csy_role_auth_mpg.role_cd IS '권한그룹코드';
COMMENT ON COLUMN base_scm.csy_role_auth_mpg.role_div_cd IS '권한그룹구문코드';
COMMENT ON COLUMN base_scm.csy_role_auth_mpg.role_type_cd IS '권한그룹유형코드 - 기본역할,추가역할';
COMMENT ON COLUMN base_scm.csy_role_auth_mpg.auth_cd_lst IS '권한코드목록';
COMMENT ON COLUMN base_scm.csy_role_auth_mpg.creater IS '생성자';
COMMENT ON COLUMN base_scm.csy_role_auth_mpg.create_dtime IS '생성일시';
COMMENT ON COLUMN base_scm.csy_role_auth_mpg.updater IS '수정자';
COMMENT ON COLUMN base_scm.csy_role_auth_mpg.update_dtime IS '수정일시';

-- 역할별권한코드맵핑 기본키
ALTER TABLE base_scm.csy_role_auth_mpg
    ADD CONSTRAINT PK_csy_role_auth_mpg
        PRIMARY KEY (role_auth_mpg_id);

-- 부서 테이블
CREATE TABLE base_scm.cco_dept (
                                   dept_cd          VARCHAR(50)  NOT NULL,
                                   up_dept_cd       VARCHAR(50)  NOT NULL,
                                   dept_nm          VARCHAR(200) NOT NULL,
                                   dept_abbr_nm     VARCHAR(200) NULL,
                                   dept_eng_nm      VARCHAR(200) NULL,
                                   dept_eng_abbr_nm VARCHAR(200) NULL,
                                   dept_lvl         INTEGER      NOT NULL,
                                   sort_order       INTEGER      NOT NULL,
                                   depthead_id      VARCHAR(50)  NULL,
                                   dept_type_cd     VARCHAR(50)  NOT NULL,
                                   loc_div_cd       VARCHAR(50)  NULL,
                                   dept_open_dt     DATE         NOT NULL,
                                   dept_close_dt    DATE         NULL,
                                   tel_no           VARCHAR(50)  NULL,
                                   fax_no           VARCHAR(50)  NULL,
                                   zipcd            VARCHAR(10)  NULL,
                                   addr1            VARCHAR(500) NULL,
                                   addr2            VARCHAR(500) NULL,
                                   use_yn           CHAR(1)      NOT NULL DEFAULT 'Y',
                                   del_yn           CHAR(1)      NOT NULL DEFAULT 'N',
                                   creater          VARCHAR(50)  NOT NULL,
                                   create_dtime     TIMESTAMPTZ  NOT NULL,
                                   updater          VARCHAR(50)  NOT NULL,
                                   update_dtime     TIMESTAMPTZ  NOT NULL
);

-- 부서 테이블 컬럼 설명
COMMENT ON TABLE base_scm.cco_dept IS '부서 마스터 테이블';
COMMENT ON COLUMN base_scm.cco_dept.dept_cd IS '부서코드';
COMMENT ON COLUMN base_scm.cco_dept.up_dept_cd IS '현재 부서의 상위부서 연결을 위한 코드';
COMMENT ON COLUMN base_scm.cco_dept.dept_nm IS '부서명';
COMMENT ON COLUMN base_scm.cco_dept.dept_abbr_nm IS '부서약어명';
COMMENT ON COLUMN base_scm.cco_dept.dept_eng_nm IS '부서 영문명';
COMMENT ON COLUMN base_scm.cco_dept.dept_eng_abbr_nm IS '부서영문 약어명';
COMMENT ON COLUMN base_scm.cco_dept.dept_lvl IS '부서를 Tree로 표기하기 위한 부서 레벨';
COMMENT ON COLUMN base_scm.cco_dept.sort_order IS '정렬순서';
COMMENT ON COLUMN base_scm.cco_dept.depthead_id IS '부서장의 사용자아이디';
COMMENT ON COLUMN base_scm.cco_dept.dept_type_cd IS '부서유형코드 - 검사/영업/외부';
COMMENT ON COLUMN base_scm.cco_dept.loc_div_cd IS '지역구분코드';
COMMENT ON COLUMN base_scm.cco_dept.dept_open_dt IS '부서개설일자';
COMMENT ON COLUMN base_scm.cco_dept.dept_close_dt IS '부서폐쇄일자';
COMMENT ON COLUMN base_scm.cco_dept.tel_no IS '전화번호';
COMMENT ON COLUMN base_scm.cco_dept.fax_no IS '팩스번호';
COMMENT ON COLUMN base_scm.cco_dept.zipcd IS '우편번호';
COMMENT ON COLUMN base_scm.cco_dept.addr1 IS '주소1';
COMMENT ON COLUMN base_scm.cco_dept.addr2 IS '주소2';
COMMENT ON COLUMN base_scm.cco_dept.use_yn IS '사용여부';
COMMENT ON COLUMN base_scm.cco_dept.del_yn IS '삭제여부';
COMMENT ON COLUMN base_scm.cco_dept.creater IS '생성자';
COMMENT ON COLUMN base_scm.cco_dept.create_dtime IS '생성일시';
COMMENT ON COLUMN base_scm.cco_dept.updater IS '수정자';
COMMENT ON COLUMN base_scm.cco_dept.update_dtime IS '수정일시';

-- 부서 테이블 기본키
ALTER TABLE base_scm.cco_dept
    ADD CONSTRAINT PK_cco_dept
        PRIMARY KEY (dept_cd);

-- 부서 테이블 인덱스
CREATE INDEX T_DEPT_IDX02 ON base_scm.cco_dept(dept_type_cd);
CREATE INDEX T_DEPT_IDX01 ON base_scm.cco_dept(up_dept_cd);

-- 사용자 테이블
CREATE TABLE base_scm.cco_user (
                                   user_id          VARCHAR(50)        NOT NULL,
                                   user_nm          VARCHAR(100)       NOT NULL,
                                   dept_cd          VARCHAR(50)        NULL,
                                   emp_no           VARCHAR(50)        NULL,
                                   lang_type_cd     VARCHAR(50)        NULL,
                                   natn_cd          VARCHAR(50)        NULL,
                                   user_eng_nm      VARCHAR(100)       NULL,
                                   ofpo_cd          VARCHAR(50)        NULL,
                                   jbpo_cd          VARCHAR(50)        NULL,
                                   email_addr       VARCHAR(100)       NULL,
                                   bz_mobl_phno     VARCHAR(50)        NULL,
                                   mobl_phno        VARCHAR(50)        NULL,
                                   offc_tel_no      VARCHAR(50)        NULL,
                                   offc_extn_tel_no VARCHAR(4)         NULL,
                                   empl_div_cd      VARCHAR(50)        NOT NULL,
                                   user_stat        VARCHAR(50)        NOT NULL,
                                   pswd             VARCHAR(100)       NULL,
                                   pswd_chng_dt     TIMESTAMPTZ        NULL,
                                   pswd_intl_yn     CHAR(1)            NOT NULL,
                                   login_fail_num   INTEGER            NOT NULL,
                                   last_login_dtime TIMESTAMPTZ        NULL,
                                   ecny_dt          DATE               NOT NULL,
                                   lcny_dt          DATE               NULL,
                                   basic_role_cd    VARCHAR(50)        NULL,
                                   add_role_lst     VARCHAR(500)       NULL,
                                   remark           VARCHAR(2000)      NULL,
                                   use_yn           CHAR(1)            NOT NULL DEFAULT 'Y',
                                   del_yn           CHAR(1)            NOT NULL DEFAULT 'N',
                                   creater          VARCHAR(50)        NOT NULL,
                                   create_dtime     TIMESTAMPTZ        NOT NULL,
                                   updater          VARCHAR(50)        NOT NULL,
                                   update_dtime     TIMESTAMPTZ        NOT NULL
);

-- 사용자 테이블 컬럼 설명
COMMENT ON TABLE base_scm.cco_user IS '사용자 마스터 테이블';
COMMENT ON COLUMN base_scm.cco_user.user_id IS '사용자아이디';
COMMENT ON COLUMN base_scm.cco_user.user_nm IS '사용자명';
COMMENT ON COLUMN base_scm.cco_user.dept_cd IS '부서코드';
COMMENT ON COLUMN base_scm.cco_user.emp_no IS '사번';
COMMENT ON COLUMN base_scm.cco_user.lang_type_cd IS '사용자의 언어유형 (예 : 한국이름의 경우 KR)';
COMMENT ON COLUMN base_scm.cco_user.natn_cd IS '사용자의 국가';
COMMENT ON COLUMN base_scm.cco_user.user_eng_nm IS '영문이름';
COMMENT ON COLUMN base_scm.cco_user.ofpo_cd IS '직급코드';
COMMENT ON COLUMN base_scm.cco_user.jbpo_cd IS '직책코드';
COMMENT ON COLUMN base_scm.cco_user.email_addr IS '이메일주소';
COMMENT ON COLUMN base_scm.cco_user.bz_mobl_phno IS '업무용휴대폰번호';
COMMENT ON COLUMN base_scm.cco_user.mobl_phno IS '휴대폰번호';
COMMENT ON COLUMN base_scm.cco_user.offc_tel_no IS '사무실전화번호';
COMMENT ON COLUMN base_scm.cco_user.offc_extn_tel_no IS '사무실내선번호';
COMMENT ON COLUMN base_scm.cco_user.empl_div_cd IS '직원구분코드 : 정직원,계약직,외부직원';
COMMENT ON COLUMN base_scm.cco_user.user_stat IS '사용자 상태 : 임시, 재직, 휴직, 퇴직';
COMMENT ON COLUMN base_scm.cco_user.pswd IS '사용자의 비밀번호';
COMMENT ON COLUMN base_scm.cco_user.pswd_chng_dt IS '비밀번호 변경한 일시';
COMMENT ON COLUMN base_scm.cco_user.pswd_intl_yn IS '비밀번호의 초기화 여부 디폴트 ''N''';
COMMENT ON COLUMN base_scm.cco_user.login_fail_num IS '로그인실패횟수';
COMMENT ON COLUMN base_scm.cco_user.last_login_dtime IS '마지막로그인일시';
COMMENT ON COLUMN base_scm.cco_user.ecny_dt IS '입사일자';
COMMENT ON COLUMN base_scm.cco_user.lcny_dt IS '퇴사일자';
COMMENT ON COLUMN base_scm.cco_user.basic_role_cd IS '기본역할코드';
COMMENT ON COLUMN base_scm.cco_user.add_role_lst IS '추가역할목록';
COMMENT ON COLUMN base_scm.cco_user.remark IS '비고';
COMMENT ON COLUMN base_scm.cco_user.use_yn IS '사용여부';
COMMENT ON COLUMN base_scm.cco_user.del_yn IS '삭제여부';
COMMENT ON COLUMN base_scm.cco_user.creater IS '생성자';
COMMENT ON COLUMN base_scm.cco_user.create_dtime IS '생성일시';
COMMENT ON COLUMN base_scm.cco_user.updater IS '수정자';
COMMENT ON COLUMN base_scm.cco_user.update_dtime IS '수정일시';

-- 사용자 테이블 기본키
ALTER TABLE base_scm.cco_user
    ADD CONSTRAINT PK_cco_user
        PRIMARY KEY (user_id);

-- 사용자 테이블 인덱스
CREATE INDEX T_USER_IDX01 ON base_scm.cco_user(email_addr);
CREATE INDEX T_USER_IDX02 ON base_scm.cco_user(dept_cd);
CREATE INDEX T_USER_IDX03 ON base_scm.cco_user(user_nm);

-- 로그인로그 테이블
CREATE TABLE base_scm.csy_login_log (
                                        login_log_id   BIGSERIAL    NOT NULL,
                                        user_id        VARCHAR(50)  NOT NULL,
                                        dept_nm        VARCHAR(200) NULL,
                                        user_nm        VARCHAR(100) NULL,
                                        access_ip_addr VARCHAR(50)  NULL,
                                        mac_addr       VARCHAR(50)  NULL,
                                        login_dtime    TIMESTAMPTZ  NULL,
                                        logout_dtime   TIMESTAMPTZ  NULL,
                                        creater        VARCHAR(50)  NOT NULL,
                                        create_dtime   TIMESTAMPTZ  NOT NULL,
                                        updater        VARCHAR(50)  NOT NULL,
                                        update_dtime   TIMESTAMPTZ  NOT NULL
);

-- 로그인로그 테이블 컬럼 설명
COMMENT ON TABLE base_scm.csy_login_log IS '사용자의 로그인 로그 이력 관리';
COMMENT ON COLUMN base_scm.csy_login_log.login_log_id IS '로그인로그아이디';
COMMENT ON COLUMN base_scm.csy_login_log.user_id IS '사용자아이디';
COMMENT ON COLUMN base_scm.csy_login_log.dept_nm IS '로그인한 사용자의 부서명';
COMMENT ON COLUMN base_scm.csy_login_log.user_nm IS '로그인한 사용자명';
COMMENT ON COLUMN base_scm.csy_login_log.access_ip_addr IS '접속자의 IP주소';
COMMENT ON COLUMN base_scm.csy_login_log.mac_addr IS '접속자의 MAC 주소';
COMMENT ON COLUMN base_scm.csy_login_log.login_dtime IS '로그인일시';
COMMENT ON COLUMN base_scm.csy_login_log.logout_dtime IS '로그아웃일시';
COMMENT ON COLUMN base_scm.csy_login_log.creater IS '생성자';
COMMENT ON COLUMN base_scm.csy_login_log.create_dtime IS '생성일시';
COMMENT ON COLUMN base_scm.csy_login_log.updater IS '수정자';
COMMENT ON COLUMN base_scm.csy_login_log.update_dtime IS '수정일시';

-- 로그인로그 테이블 기본키
ALTER TABLE base_scm.csy_login_log
    ADD CONSTRAINT PK_T_LOGN_LOG
        PRIMARY KEY (login_log_id);

-- 외래키 제약조건
ALTER TABLE base_scm.cco_user
    ADD CONSTRAINT FK_cco_dept_TO_cco_user
        FOREIGN KEY (dept_cd)
            REFERENCES base_scm.cco_dept (dept_cd);

ALTER TABLE base_scm.cco_dept
    ADD CONSTRAINT FK_cco_dept_TO_cco_dept
        FOREIGN KEY (up_dept_cd)
            REFERENCES base_scm.cco_dept (dept_cd);

-- 메뉴
CREATE TABLE base_scm.csy_menu (
                                           menu_id      BIGINT       NOT NULL COMMENT '메뉴아이디', -- 메뉴아이디
                                           menu_nm      VARCHAR(200) NOT NULL COMMENT '메뉴명', -- 메뉴명
                                           site_cd      VARCHAR(50)  NULL     COMMENT '사이트코드', -- 사이트코드
                                           up_menu_id   BIGINT       NULL     COMMENT '상위메뉴아이디', -- 상위메뉴아이디
                                           menu_desc    VARCHAR(200) NULL     COMMENT '메뉴설명', -- 메뉴설명
                                           depth        INT          NOT NULL COMMENT '계층', -- 계층
                                           sort_order   INT          NOT NULL COMMENT '정렬순서', -- 정렬순서
                                           menu_type    VARCHAR(50)  NOT NULL COMMENT '메뉴유형', -- 메뉴유형
                                           menu_icon    VARCHAR(100) NULL     COMMENT '메뉴아이콘', -- 메뉴아이콘
                                           resource_id  BIGINT       NULL     COMMENT '리소스아이디', -- 리소스아이디
                                           use_yn       CHAR(1)      NOT NULL COMMENT '사용여부', -- 사용여부
                                           del_yn       CHAR(1)      NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                           creater      VARCHAR(50)  NOT NULL COMMENT '생성자', -- 생성자
                                           create_dtime DATETIME     NOT NULL COMMENT '생성일시', -- 생성일시
                                           updater      VARCHAR(50)  NOT NULL COMMENT '수정자', -- 수정자
                                           update_dtime DATETIME     NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '메뉴';

-- 메뉴
ALTER TABLE base_scm.csy_menu
    ADD CONSTRAINT
        PRIMARY KEY (
                     menu_id -- 메뉴아이디
            );

-- 시스템코드
CREATE TABLE base_scm.csy_system_code (
                                                  cd           VARCHAR(50)   NOT NULL COMMENT '시스템코드', -- 코드
                                                  cd_nm        VARCHAR(100)  NOT NULL COMMENT '시스템코드명', -- 코드명
                                                  cd_desc      VARCHAR(500)  NULL     COMMENT '코드설명', -- 코드설명
                                                  cate_cd      VARCHAR(50)   NULL     COMMENT '분류코드', -- 분류코드
                                                  depth        INT           NOT NULL COMMENT '계층', -- 계층
                                                  up_cd        VARCHAR(50)   NULL     COMMENT '상위코드', -- 상위코드
                                                  sort_order   INT           NOT NULL COMMENT '정렬순서', -- 정렬순서
                                                  etc1         VARCHAR(200)  NULL     COMMENT '특수한경우사용1', -- 기타1
                                                  etc2         VARCHAR(200)  NULL     COMMENT '특수한경우사용2', -- 기타2
                                                  etc3         VARCHAR(200)  NULL     COMMENT '특수한경우사용3', -- 기타3
                                                  remark       VARCHAR(1000) NULL     COMMENT '비고', -- 비고
                                                  use_yn       CHAR(1)       NOT NULL COMMENT '사용여부', -- 사용여부
                                                  del_yn       CHAR(1)       NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                                  creater      VARCHAR(50)   NOT NULL COMMENT '생성자', -- 생성자
                                                  create_dtime DATETIME      NOT NULL COMMENT '생성일시', -- 생성일시
                                                  updater      VARCHAR(50)   NOT NULL COMMENT '수정자', -- 수정자
                                                  update_dtime DATETIME      NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '코드';

-- 시스템코드
ALTER TABLE base_scm.csy_system_code
    ADD CONSTRAINT
        PRIMARY KEY (
                     cd -- 코드
            );

-- sys_code_sys_code_CD_fk
CREATE INDEX sys_code_sys_code_CD_fk
    ON base_scm.csy_system_code( -- 시스템코드
        );


-- 연도별공휴일
CREATE TABLE base_scm.csy_holy (
                                        holy_id      BIGINT       NOT NULL COMMENT '공휴일아이디', -- 공휴일아이디
                                        holy_nm      VARCHAR(100) NOT NULL COMMENT '공휴일명', -- 공휴일명
                                        holy_dt      DATE         NOT NULL COMMENT '공휴일일자', -- 공휴일일자
                                        apply_year   VARCHAR(4)   NOT NULL COMMENT '적용연도', -- 적용년도
                                        del_yn       CHAR(1)      NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                        creater      VARCHAR(50)  NOT NULL COMMENT '생성자', -- 생성자
                                        create_dtime DATETIME     NOT NULL COMMENT '생성일시', -- 생성일시
                                        updater      VARCHAR(50)  NOT NULL COMMENT '수정자', -- 수정자
                                        update_dtime DATETIME     NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '연도별공휴일';

-- 연도별공휴일
ALTER TABLE base_scm.csy_holy
    ADD CONSTRAINT PK_csy_holy -- 연도별공휴일 기본키
        PRIMARY KEY (
                     holy_id -- 공휴일아이디
            );

-- 첨부파일
CREATE TABLE base_scm.csy_atch_file (
                                             atch_file_id      BIGINT             NOT NULL COMMENT '첨부파일아이디', -- 첨부파일아이디
                                             atch_file_grup_no INT                NOT NULL COMMENT '순번', -- 첨부파일그룹번호
                                             file_type_cd      VARCHAR(50)        NOT NULL COMMENT '파일유형코드', -- 파일유형코드
                                             file_nm           VARCHAR(200)       NOT NULL COMMENT '파일명', -- 파일명
                                             COL               <데이터 타입 없음> NULL     COMMENT '파일경로', -- 파일경로
                                             origin_file_nm    VARCHAR(200)       NOT NULL COMMENT '원래파일명', -- 원래파일명
                                             file_ext          VARCHAR(10)        NOT NULL COMMENT '파일확장자', -- 파일확장자
                                             file_size         VARCHAR(500)       NOT NULL COMMENT '파일크기', -- 파일크기
                                             mime_type_cd      VARCHAR(50)        NOT NULL COMMENT 'MIME유형코드', -- MIME유형코드
                                             del_yn            CHAR(1)            NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                             creater           VARCHAR(50)        NOT NULL COMMENT '생성자', -- 생성자
                                             create_dtime      DATETIME           NOT NULL COMMENT '생성일시', -- 생성일시
                                             updater           VARCHAR(50)        NOT NULL COMMENT '수정자', -- 수정자
                                             update_dtime      DATETIME           NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '첨부파일';

-- 첨부파일
ALTER TABLE base_scm.csy_atch_file
    ADD CONSTRAINT PK_csy_atch_file -- 첨부파일 기본키
        PRIMARY KEY (
                     atch_file_id -- 첨부파일아이디
            );

-- 활동로그
CREATE TABLE LIS_ADMIN.csy_action_log (
                                              action_log_id   BIGINT             NOT NULL COMMENT '활동로그아이디', -- 활동로그아이디
                                              menu_id         BIGINT             NULL     COMMENT '메뉴아이디', -- 메뉴아이디
                                              program_id      BIGINT             NULL     COMMENT '프로그램아이디', -- 프로그램아이디
                                              COL             <데이터 타입 없음> NULL     COMMENT '화면리소스아이디', -- 화면리소스아이디
                                              COL2            <데이터 타입 없음> NULL     COMMENT 'api리소스아이디', -- api리소스아이디
                                              program_path    VARCHAR(500)       NULL     COMMENT '프로그램의 경로', -- 프로그램경로
                                              api_url         VARCHAR(1000)      NULL     COMMENT 'API URL', -- APIURL
                                              req_param       VARCHAR(4000)      NULL     COMMENT '요청 파라미터', -- 요청파라미터
                                              access_ip_addr  VARCHAR(50)        NULL     COMMENT '사용자 IP', -- 접근아이피주소
                                              access_mac_addr VARCHAR(50)        NULL     COMMENT '접속자의 MAC 주소', -- 접근MAC주소
                                              evnt_cont       VARCHAR(200)       NULL     COMMENT '이벤트내용 - 추후 제거', -- 이벤트내용
                                              down_file_nm    VARCHAR(1000)      NULL     COMMENT '다운로드파일명', -- 다운로드파일명
                                              creater         VARCHAR(50)        NOT NULL COMMENT '생성자', -- 생성자
                                              create_dtime    DATETIME           NOT NULL COMMENT '생성일시' -- 생성일시
)
    COMMENT '넥사크로 임시 LOG 관리';

-- 활동로그
ALTER TABLE LIS_ADMIN.csy_action_log
    ADD CONSTRAINT PK_csy_action_log -- 활동로그 기본키
        PRIMARY KEY (
                     action_log_id -- 활동로그아이디
            );

-- 배치작업정보
CREATE TABLE COMMON.csy_batch_job_info (
                                               batch_job_id   BIGINT        NOT NULL COMMENT '배치작업아이디 ', -- 배치작업아이디
                                               batch_job_nm   VARCHAR(200)  NOT NULL COMMENT '배치작업명', -- 배치작업명
                                               bz_div_cd      VARCHAR(50)   NULL     COMMENT '시스템코드', -- 업무구분코드
                                               batch_job_desc VARCHAR(1000) NULL     COMMENT '배치설명', -- 배치작업설명
                                               job_id         VARCHAR(50)   NULL     COMMENT '작업아이디', -- 작업아이디
                                               batch_type_cd  VARCHAR(50)   NOT NULL COMMENT '배치유형 - 즉시실행 아닌거 같다. 다른 용도로 활용', -- 배치유형코드
                                               run_sche       VARCHAR(1000) NULL     COMMENT '실행스케줄', -- 실행스케줄
                                               charge_id      VARCHAR(50)   NULL     COMMENT '배치 작업 담당자 아이', -- 담당자아이디
                                               dup_run_yn     CHAR(1)       NOT NULL DEFAULT 'Y' COMMENT '중복실행가능여부', -- 중복실행여부
                                               use_yn         CHAR(1)       NOT NULL DEFAULT 'Y' COMMENT '사용여부', -- 사용여부
                                               del_yn         CHAR(1)       NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                               creater        VARCHAR(50)   NOT NULL COMMENT '생성자', -- 생성자
                                               create_dtime   DATETIME      NOT NULL COMMENT '생성일시', -- 생성일시
                                               updater        VARCHAR(50)   NOT NULL COMMENT '수정자', -- 수정자
                                               update_dtime   DATETIME      NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '배차작업정보 테이블';

-- 배치작업정보
ALTER TABLE COMMON.csy_batch_job_info
    ADD CONSTRAINT PK_T_BTCH_JOB_INFO -- 배치작업정보 기본키
        PRIMARY KEY (
                     batch_job_id -- 배치작업아이디
            );

-- 배치실행결과
CREATE TABLE COMMON.csy_batch_run_rslt (
                                               batch_job_run_id BIGINT      NOT NULL COMMENT '배치작업실행아이디', -- 배치작업실행아이디
                                               batch_stat_cd    VARCHAR(50) NOT NULL COMMENT '프로세스아이디', -- 배치상태코드
                                               batch_job_id     BIGINT      NULL     COMMENT '배치작업아이디', -- 배치작업아이디
                                               start_dtime      DATETIME    NULL     COMMENT '사용자아이디', -- 시작일시
                                               end_dtime        DATETIME    NULL     COMMENT '실행결과', -- 종료일시
                                               proc_cnt         INT         NULL     COMMENT '사용자아이디', -- 처리건수
                                               batch_run_rslt   TEXT        NULL     COMMENT '실행결과', -- 배치실행결과
                                               creater          VARCHAR(50) NOT NULL COMMENT '생성자', -- 생성자
                                               create_dtime     DATETIME    NOT NULL COMMENT '생성일시', -- 생성일시
                                               updater          VARCHAR(50) NOT NULL COMMENT '수정자', -- 수정자
                                               update_dtime     DATETIME    NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '배치실행결과 테이블';

-- 배치실행결과
ALTER TABLE COMMON.csy_batch_run_rslt
    ADD CONSTRAINT PK_csy_batch_run_rslt -- 배치실행결과 기본키
        PRIMARY KEY (
                     batch_job_run_id -- 배치작업실행아이디
            );

-- SMS이메일템플릿관리
CREATE TABLE SALS.csy_sms_email_tmpl_mgmt (
                                                  tmpl_id      BIGINT       NOT NULL COMMENT '템플릿아이디', -- 템플릿아이디
                                                  tmpl_div_cd  VARCHAR(50)  NULL     COMMENT '템플릿유형코드', -- 템플릿구분코드
                                                  tmpl_title   VARCHAR(200) NULL     COMMENT '템플릿제목', -- 템플릿제목
                                                  tmpl_cont    TEXT         NULL     COMMENT '템플릿내용', -- 템플릿내용
                                                  use_yn       CHAR(1)      NOT NULL COMMENT '사용여부', -- 사용여부
                                                  del_yn       CHAR(1)      NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                                  creater      VARCHAR(50)  NOT NULL COMMENT '생성자', -- 생성자
                                                  create_dtime DATETIME     NOT NULL COMMENT '생성일시', -- 생성일시
                                                  updater      VARCHAR(50)  NOT NULL COMMENT '수정자', -- 수정자
                                                  update_dtime DATETIME     NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT 'SMS템플릿관리';

-- SMS이메일템플릿관리
ALTER TABLE SALS.csy_sms_email_tmpl_mgmt
    ADD CONSTRAINT PK_csy_sms_email_tmpl_mgmt -- SMS이메일템플릿관리 기본키
        PRIMARY KEY (
                     tmpl_id -- 템플릿아이디
            );

-- 공지
CREATE TABLE LIS_ADMIN.cco_noti (
                                        noti_id            BIGINT        NOT NULL COMMENT '공지사항아이디', -- 공지아이디
                                        noti_type_cd       VARCHAR(50)   NOT NULL COMMENT '공지유형코드', -- 공지유형코드
                                        noti_title         VARCHAR(200)  NOT NULL COMMENT '공지 제목', -- 공지제목
                                        noti_cont          VARCHAR(4000) NOT NULL COMMENT '공지 본문', -- 공지내용
                                        putup_yn           CHAR(1)       NOT NULL COMMENT '공지여부', -- 게시여부
                                        pop_noti_yn        CHAR(1)       NOT NULL COMMENT '팝업게시여부', -- 팝업공지여부
                                        top_putup_start_dt DATE          NULL     COMMENT '상단게시시작일자', -- 상단게시시작일자
                                        top_putup_end_dt   DATE          NULL     COMMENT '상단게시종료일자', -- 상단게시종료일자
                                        read_cnt           INT           NULL     COMMENT '조회수', -- 조회건수
                                        rprs_img_file_id   BIGINT        NULL     COMMENT '대표이미지파일아이디', -- 대표이미지파일아이디
                                        noti_atch_file_id  BIGINT        NULL     COMMENT '공지첨부파일아이디', -- 공지첨부파일아이디
                                        use_yn             CHAR(1)       NOT NULL COMMENT '사용여부', -- 사용여부
                                        del_yn             CHAR(1)       NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                        creater            VARCHAR(50)   NOT NULL COMMENT '생성자', -- 생성자
                                        create_dtime       DATETIME      NOT NULL COMMENT '생성일시', -- 생성일시
                                        updater            VARCHAR(50)   NOT NULL COMMENT '수정자', -- 수정자
                                        update_dtime       DATETIME      NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '공지사항 테이블';

-- 공지
ALTER TABLE LIS_ADMIN.cco_noti
    ADD CONSTRAINT PK_cco_noti -- 공지 기본키
        PRIMARY KEY (
                     noti_id -- 공지아이디
            );

-- 업무기준분류코드
CREATE TABLE LIS_ADMIN.cco_bz_stnd_cd (
                                              cate_cd      VARCHAR(50)   NOT NULL COMMENT '분류코드', -- 분류코드
                                              cate_nm      VARCHAR(100)  NOT NULL COMMENT '분류명', -- 분류명
                                              bz_div_cd    VARCHAR(100)  NOT NULL COMMENT '업무구분코드', -- 업무구분코드
                                              desc         VARCHAR(1000) NULL     COMMENT '설명', -- 설명
                                              conf_val     TEXT          NULL     COMMENT '설정값(jason 타입으로 처리해야함)', -- 설정값(데이터)
                                              use_yn       CHAR(1)       NOT NULL DEFAULT 'Y' COMMENT '사용여부', -- 사용여부
                                              del_yn       CHAR(1)       NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                              creater      VARCHAR(50)   NOT NULL COMMENT '생성자', -- 생성자
                                              create_dtime DATETIME      NOT NULL COMMENT '생성일시', -- 생성일시
                                              updater      VARCHAR(50)   NOT NULL COMMENT '수정자', -- 수정자
                                              update_dtime DATETIME      NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '공통업무기준대분류코드';

-- 업무기준분류코드
ALTER TABLE LIS_ADMIN.cco_bz_stnd_cd
    ADD CONSTRAINT PK_cco_bz_stnd_cd -- 업무기준분류코드 기본키
        PRIMARY KEY (
                     cate_cd -- 분류코드
            );

-- 업무데이터
CREATE TABLE LIS_ADMIN.cco_bz_data (
                                           cate_cd      VARCHAR(50)  NOT NULL COMMENT '대분류코드', -- 분류코드
                                           seq          INT          NOT NULL COMMENT '순번', -- 순번
                                           item_val01   VARCHAR(500) NULL     COMMENT '항목값01', -- 항목값(데이터)1
                                           item_val02   VARCHAR(500) NULL     COMMENT '항목값02', -- 항목값(데이터)2
                                           item_val03   VARCHAR(500) NULL     COMMENT '항목값03', -- 항목값(데이터)3
                                           item_val04   VARCHAR(500) NULL     COMMENT '항목값04', -- 항목값(데이터)4
                                           item_val05   VARCHAR(500) NULL     COMMENT '항목값05', -- 항목값(데이터)5
                                           item_val06   VARCHAR(500) NULL     COMMENT '항목값06', -- 항목값(데이터)6
                                           item_val07   VARCHAR(500) NULL     COMMENT '항목값07', -- 항목값(데이터)7
                                           item_val08   VARCHAR(500) NULL     COMMENT '항목값08', -- 항목값(데이터)8
                                           item_val09   VARCHAR(500) NULL     COMMENT '항목값09', -- 항목값(데이터)9
                                           item_val10   VARCHAR(500) NULL     COMMENT '항목값10', -- 항목값(데이터)10
                                           use_yn       CHAR(1)      NOT NULL DEFAULT 'Y' COMMENT '사용여부', -- 사용여부
                                           del_yn       CHAR(1)      NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                           creater      VARCHAR(50)  NOT NULL COMMENT '생성자', -- 생성자
                                           create_dtime DATETIME     NOT NULL COMMENT '생성일시', -- 생성일시
                                           updater      VARCHAR(50)  NOT NULL COMMENT '수정자', -- 수정자
                                           update_dtime DATETIME     NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '공통업무기준소분류코드';

-- 업무데이터
ALTER TABLE LIS_ADMIN.cco_bz_data
    ADD CONSTRAINT PK_cco_bz_data -- 업무데이터 기본키
        PRIMARY KEY (
                     cate_cd, -- 분류코드
                     seq      -- 순번
            );

-- 업무데이터 인덱스
CREATE INDEX IX_cco_bz_data
    ON LIS_ADMIN.cco_bz_data( -- 업무데이터
                                 cate_cd ASC -- 분류코드
        );

-- 업무데이터 인덱스2
CREATE INDEX IX_cco_bz_data2
    ON LIS_ADMIN.cco_bz_data( -- 업무데이터
        );

-- 시스템분류코드
CREATE TABLE LIS_ADMIN.csy_cate_code (
                                             cate_cd      VARCHAR(50)   NOT NULL COMMENT '분류아이디', -- 분류코드
                                             cate_nm      VARCHAR(100)  NOT NULL COMMENT '분류명', -- 분류명
                                             cate_cont    VARCHAR(500)  NULL     COMMENT '분류내용', -- 분류내용
                                             bz_div_cd    VARCHAR(50)   NULL     COMMENT '업무구분코드', -- 업무구분코드
                                             sort_order   INT           NULL     COMMENT '정렬순서', -- 정렬순서
                                             etc1         VARCHAR(200)  NULL     COMMENT '항목명01', -- 기타1
                                             etc2         VARCHAR(200)  NULL     COMMENT '항목명02', -- 기타2
                                             etc3         VARCHAR(200)  NULL     COMMENT '항목명03', -- 기타3
                                             remark       VARCHAR(1000) NULL     COMMENT '비고', -- 비고
                                             use_yn       CHAR(1)       NOT NULL COMMENT '사용여부', -- 사용여부
                                             del_yn       CHAR(1)       NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                             creater      VARCHAR(50)   NOT NULL COMMENT '생성자', -- 생성자
                                             create_dtime DATETIME      NOT NULL COMMENT '생성일시', -- 생성일시
                                             updater      VARCHAR(50)   NOT NULL COMMENT '수정자', -- 수정자
                                             update_dtime DATETIME      NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '공통코드 카테고리';

-- 시스템분류코드
ALTER TABLE LIS_ADMIN.csy_cate_code
    ADD CONSTRAINT PK_csy_cate_code -- 시스템분류코드 기본키
        PRIMARY KEY (
                     cate_cd -- 분류코드
            );

-- 회사
CREATE TABLE SALS.cco_company (
                                      comp_cd            VARCHAR(50)  NOT NULL COMMENT '회사코드', -- 회사코드
                                      comp_nm            VARCHAR(50)  NOT NULL COMMENT '회사명', -- 회사명
                                      rprs_nm            VARCHAR(50)  NULL     COMMENT '대표자명', -- 대표자명
                                      comp_div_cd        VARCHAR(50)  NULL     COMMENT '회사구분코드', -- 회사구분코드
                                      comp_type_cd       VARCHAR(50)  NULL     COMMENT '회사유형코드', -- 회사유형코드
                                      bzse_nm            VARCHAR(100) NULL     COMMENT '업종명', -- 업종명
                                      bztp_nm            VARCHAR(100) NULL     COMMENT '업태명', -- 업태명
                                      tel_no             VARCHAR(50)  NULL     COMMENT '전화번호', -- 전화번호
                                      fax_no             VARCHAR(50)  NULL     COMMENT '팩스번호', -- 팩스번호
                                      zipcd              VARCHAR(10)  NULL     COMMENT '우편번호', -- 우편번호
                                      addr1              VARCHAR(500) NULL     COMMENT '주소1', -- 주소1
                                      addr2              VARCHAR(500) NULL     COMMENT '주소2', -- 주소2
                                      bizrno             VARCHAR(50)  NULL     COMMENT '사업자등록번호', -- 사업자등록번호
                                      comp_logo_img_path VARCHAR(500) NULL     COMMENT '회사로고이미지', -- 회사로고이미지경로
                                      use_yn             CHAR(1)      NOT NULL COMMENT '사용여부', -- 사용여부
                                      del_yn             CHAR(1)      NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                      creater            VARCHAR(50)  NOT NULL COMMENT '생성자', -- 생성자
                                      create_dtime       DATETIME     NOT NULL COMMENT '생성일시', -- 생성일시
                                      updater            VARCHAR(50)  NOT NULL COMMENT '수정자', -- 수정자
                                      update_dtime       DATETIME     NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '회사';

-- 회사
ALTER TABLE SALS.cco_company
    ADD CONSTRAINT PK_cco_company -- 회사 기본키
        PRIMARY KEY (
                     comp_cd -- 회사코드
            );

-- 기준공휴일
CREATE TABLE base_scm.csy_holy2 (
                                         holy_id      BIGINT             NOT NULL COMMENT '공휴일아이디', -- 공휴일아이디
                                         holy_nm      VARCHAR(100)       NOT NULL COMMENT '공휴일명', -- 공휴일명
                                         holy_dt      DATE               NOT NULL COMMENT '공휴일일자', -- 공휴일일자
                                         COL          <데이터 타입 없음> NULL     COMMENT '양력여부', -- 양력여부
                                         del_yn       CHAR(1)            NOT NULL DEFAULT 'N' COMMENT '삭제여부', -- 삭제여부
                                         creater      VARCHAR(50)        NOT NULL COMMENT '생성자', -- 생성자
                                         create_dtime DATETIME           NOT NULL COMMENT '생성일시', -- 생성일시
                                         updater      VARCHAR(50)        NOT NULL COMMENT '수정자', -- 수정자
                                         update_dtime DATETIME           NOT NULL COMMENT '수정일시' -- 수정일시
)
    COMMENT '기준공휴일';

-- 기준공휴일
ALTER TABLE base_scm.csy_holy2
    ADD CONSTRAINT PK_csy_holy2 -- 기준공휴일 기본키
        PRIMARY KEY (
                     holy_id -- 공휴일아이디
            );

-- 메뉴
ALTER TABLE base_scm.csy_menu
    ADD CONSTRAINT FK_csy_menu_TO_csy_menu -- 메뉴 -> 메뉴
        FOREIGN KEY (
                     up_menu_id -- 상위메뉴아이디
            )
            REFERENCES base_scm.csy_menu ( -- 메뉴
                                                  menu_id -- 메뉴아이디
                );

-- 메뉴
ALTER TABLE base_scm.csy_menu
    ADD CONSTRAINT FK_csy_resource_TO_csy_menu -- 리소스 -> 메뉴
        FOREIGN KEY (
                     resource_id -- 리소스아이디
            )
            REFERENCES base_scm.csy_resource ( -- 리소스
                                                   resource_id -- 리소스아이디
                );

-- 시스템코드
ALTER TABLE base_scm.csy_system_code
    ADD CONSTRAINT FK_csy_system_code_TO_csy_system_code -- 시스템코드 -> 시스템코드
        FOREIGN KEY (
                     up_cd -- 상위코드
            )
            REFERENCES base_scm.csy_system_code ( -- 시스템코드
                                                         cd -- 코드
                );

-- 시스템코드
ALTER TABLE base_scm.csy_system_code
    ADD CONSTRAINT FK_csy_cate_code_TO_csy_system_code -- 시스템분류코드 -> 시스템코드
        FOREIGN KEY (
                     cate_cd -- 분류코드
            )
            REFERENCES LIS_ADMIN.csy_cate_code ( -- 시스템분류코드
                                                    cate_cd -- 분류코드
                );

-- 배치실행결과
ALTER TABLE COMMON.csy_batch_run_rslt
    ADD CONSTRAINT FK_csy_batch_job_info_TO_csy_batch_run_rslt -- 배치작업정보 -> 배치실행결과
        FOREIGN KEY (
                     batch_job_id -- 배치작업아이디
            )
            REFERENCES COMMON.csy_batch_job_info ( -- 배치작업정보
                                                      batch_job_id -- 배치작업아이디
                );

-- 업무데이터
ALTER TABLE LIS_ADMIN.cco_bz_data
    ADD CONSTRAINT FK_cco_bz_stnd_cd_TO_cco_bz_data -- 업무기준분류코드 -> 업무데이터
        FOREIGN KEY (
                     cate_cd -- 분류코드
            )
            REFERENCES LIS_ADMIN.cco_bz_stnd_cd ( -- 업무기준분류코드
                                                     cate_cd -- 분류코드
                );

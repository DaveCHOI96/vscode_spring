MyBatisBoard (JSPBoard의 DAO계층을 MyBatis버젼으로 변경)
======================================
- Oracle 테이블 : MEMBER / BOARD / ARTICLE / REPLY / AFILE
- JSP 기본 경로 : /webapps/jsp/
======================================

컨트롤러
======================================
- GET  /member/login
- POST /member/login
- GET  /member/logout
- GET  /member/registMember
- POST /member/registMember
- GET  /member/modifyMember
- POST /member/modifyMember
- GET /member/removeMember

- GET  /board/listBoard
- GET  /board/registBoard
- POST /board/registBoard
- GET  /board/modifyBoard
- POST /board/modifyBoard
- GET /board/removeBoard

- GET  /article/listArticle
- GET  /article/getArticle
- GET  /article/registArticle
- POST /article/registArticle
- GET  /article/modifyArticle
- POST /article/modifyArticle
- GET  /article/removeArticle

- POST /reply/registReply
- GET /reply/removeReply

- POST /fileUpload
- GET  /fileDownload
======================================

쿼리 로깅
======================================
META-INF 에 context.xml                      
WEB-INF/lib 에 log4j-ap-2.25.1.jar, log4j-core-2.25.1.jar,
                      log4jdbc-log4j2-jdbc4-1.16.jar
WEB-INF/web.xml 에 <resource-ref> 설정
WEB-INF/classes 에  log4j2.xml
SqlMapConfig.xml에 <environments> 설정
DataSourceUtil.java에 JNDI네임 맞추기                    
======================================









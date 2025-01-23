# SpringBoot-SideProject-CRUD_BackOffice_API_Basic
스프링 부트 기반의 백엔드 API 제공 프로젝트(기본)

## 설명
기본 MVC 구조에 충실한 REST API 형식으로 구성되었습니다.
- Model : H2 & Jpa
- View : `None`
- Controller : Java

---

### ⚙️ 개발 환경
- **IDE** : IntelliJ(Community - 2023.1)
- **Framework** : SpringBoot(3.x) -> v3.4.1
- **Language** : Java 17 -> Java 19(corretto-19)
- **DB** : H2 Database
- **ORM** : Jpa

### 🖥️ Tip
- **IntelliJ** : <a href="https://github.com/shoon0615/pr_crud_bo_api_basic/blob/master/README/IntelliJ.md">상세보기</a>

### ⭐️ 추가 기능(기본)
- `QueryDSL` 적용
- `data.sql` 기본 data 생성
- `ResponseEntity<ApiResponse<T>>` 반환
- `BussinessException(=Custom Exception)` 및 `ExceptionHandler` 에러 처리
- `@Valid` 유효성 검증
- `ObjectMapper` DTO Convert
- `final` 인자 고정

### 📂 디렉토리 구조(폴더)
```bash
📦main
 ┣ 📂java
 ┃ ┗ 📂com
 ┃ ┃ ┗ 📂side_project
 ┃ ┃ ┃ ┗ 📂pr_crud_bo_api
 ┃ ┃ ┃ ┃ ┣ 📂common
 ┃ ┃ ┃ ┃ ┃ ┣ 📂converter
 ┃ ┃ ┃ ┃ ┃ ┣ 📂dto
 ┃ ┃ ┃ ┃ ┃ ┣ 📂entity
 ┃ ┃ ┃ ┃ ┃ ┣ 📂enumeration
 ┃ ┃ ┃ ┃ ┃ ┣ 📂exception
 ┃ ┃ ┃ ┃ ┃ ┗ 📂repository
 ┃ ┃ ┃ ┃ ┣ 📂config
 ┃ ┃ ┃ ┃ ┃ ┣ 📂exception
 ┃ ┃ ┃ ┃ ┃ ┣ 📂jpa
 ┃ ┃ ┃ ┃ ┃ ┗ 📂logger
 ┃ ┃ ┃ ┃ ┣ 📂in
 ┃ ┃ ┃ ┃ ┃ ┣ 📂controller
 ┃ ┃ ┃ ┃ ┃ ┣ 📂dto
 ┃ ┃ ┃ ┃ ┃ ┣ 📂service
 ┃ ┃ ┃ ┃ ┃ ┗ 📂serviceImpl
 ┃ ┃ ┃ ┃ ┣ 📂out
 ┃ ┃ ┃ ┃ ┃ ┣ 📂dto
 ┃ ┃ ┃ ┃ ┃ ┣ 📂entity
 ┃ ┃ ┃ ┃ ┃ ┣ 📂repository
 ┃ ┃ ┃ ┃ ┃ ┗ 📂repositoryImpl
 ┃ ┃ ┃ ┃ ┣ 📂util
 ┃ ┃ ┃ ┃ ┗ 📜PrCrudBoApiApplication.java
 ┗ 📂resources
 ┃ ┣ 📂messages
 ┃ ┣ 📜application-url.yml
 ┃ ┣ 📜application.yml
 ┃ ┣ 📜data.sql
 ┃ ┗ 📜schema.sql
```

### 📜 디렉토리 구조(파일)
```bash
📦main
 ┣ 📂java
 ┃ ┗ 📂com
 ┃ ┃ ┗ 📂side_project
 ┃ ┃ ┃ ┗ 📂pr_crud_bo_api
 ┃ ┃ ┃ ┃ ┣ 📂common
 ┃ ┃ ┃ ┃ ┃ ┣ 📂converter
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜BooleanToYnConverter.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂dto
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂groups
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜AllGroup.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜FindGroup.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜InsertGroup.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜UpdateGroup.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂sample
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜ApiRecord.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜ErrorRecord.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜ApiResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜ErrorResponse.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂entity
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜BaseEntity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜BaseTimeEntity.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂enumeration
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂response
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜BaseCode.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜ResponseCode.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜BaseDictionary.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜TestCode.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂exception
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜BusinessException.java
 ┃ ┃ ┃ ┃ ┃ ┗ 📂repository
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜JpaRepositoryExtension.java
 ┃ ┃ ┃ ┃ ┣ 📂config
 ┃ ┃ ┃ ┃ ┃ ┣ 📂exception
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜GlobalExceptionHandler.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜ResponseStatusSetterAdvice.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂jpa
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜JpaConfig.java
 ┃ ┃ ┃ ┃ ┃ ┗ 📂logger
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜P6SpyConfig.java
 ┃ ┃ ┃ ┃ ┣ 📂in
 ┃ ┃ ┃ ┃ ┃ ┣ 📂controller
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜RestCrudController.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂dto
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📂sample
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜CrudFindRequest.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜CrudGroupRequest.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜CrudRecord.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudSaveRequest.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudRequest.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂service
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudService.java
 ┃ ┃ ┃ ┃ ┃ ┗ 📂serviceImpl
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudServiceImpl.java
 ┃ ┃ ┃ ┃ ┣ 📂out
 ┃ ┃ ┃ ┃ ┃ ┣ 📂dto
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudResponse.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂entity
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudEntity.java
 ┃ ┃ ┃ ┃ ┃ ┣ 📂repository
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜CrudEntityRepository.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudEntityRepositoryCustom.java
 ┃ ┃ ┃ ┃ ┃ ┗ 📂repositoryImpl
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜CrudEntityRepositoryImpl.java
 ┃ ┃ ┃ ┃ ┣ 📂util
 ┃ ┃ ┃ ┃ ┃ ┗ 📂utils
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ 📜ObjectMapperUtils.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ 📜RegexUtils.java
 ┃ ┃ ┃ ┃ ┗ 📜PrCrudBoApiApplication.java
 ┗ 📂resources
 ┃ ┣ 📂messages
 ┃ ┃ ┣ 📜messages.properties
 ┃ ┃ ┣ 📜messages_en_US.properties
 ┃ ┃ ┗ 📜messages_kr_KR.properties
 ┃ ┣ 📜application-url.yml
 ┃ ┣ 📜application.yml
 ┃ ┣ 📜data.sql
 ┃ ┗ 📜schema.sql
```

# IntelliJ Setting

## Basic
1. Build 및 Run `Gradle` -> `IntelliJ IDEA` 변경
![img/img_10.png](img/img_10.png)
2. Java 본인 버전으로 설정 및 Javac Options 에 `-parameters` 추가
![img/img_11.png](img/img_11.png)
3. Enable annotation processing 체크
![img/img_13.png](img/img_13.png)
4. `Project` 탭 우클릭 -> `Tree Appearance` -> `Compact Middle Packages` 체크 해제 
![img/img_14.png](img/img_14.png)

## Application
1. `Current Files...`(없음) 또는 `Application` 버튼 클릭 -> `Edit Configurations...` 클릭
![img/img_15.png](img/img_15.png)
2. 이미지 참조하여 적용 -> `-Dfile.encoding=UTF-8`
![img/img_16.png](img/img_16.png)
3. 추가 옵션 적용 -> `Modify options` -> `Add VM options`, `Exclude classes and packages`
![img/img_17.png](img/img_17.png)
4. VM options 적용
![img/img_18.png](img/img_18.png)
![img/img_19.png](img/img_19.png)
<pre>
-Xmx2027m
-Dfile.encoding=UTF-8
-Dconsole.encoding=UTF-8
-Duser.name=SangHoon
</pre>

## JavaDoc
1. JavaDoc 플러그인 설치
![img/img.png](img/img.png)
2. 파일 최상단으로 Header 적용 -> `Class`, `Interface`, `Enum`, `Record`, `AnnotationType`
![img/img_1.png](img/img_1.png)
3. File Header.java 작성
![img/img_2.png](img/img_2.png)
4. #foreach($param in $PARAMS) 부분 덮어쓰기(하단은 동일) -> `JavaDoc Method`, `JavaDoc Overriding Method`
<pre>
&lt;pre>
 * description
 * @method       : ${ELEMENT_NAME}
 * @author       : ${USER}
 * @date         : ${DATE} ${TIME}
&lt;/pre>
#if($PARAMS.size() > 0)
  * @param
  #foreach($param in $PARAMS)
    $param
  #end
#end
</pre>
![img/img_3.png](img/img_3.png)<br>
5. fix 검색 후 단축키 설정 -> `fix doc comment`
![img/img_4.png](img/img_4.png)<br>
6. 사용 예시 -> 파일 생성 시 자동 생성
![img/img_5.png](img/img_5.png)<br>
7. 사용 예시2 -> method 클릭 후 단축키 입력
![img/img_6.png](img/img_6.png)

## Encoding -> 모두 `UTF-8` 설정
![img/img_7.png](img/img_7.png)

## Git 재연결(삭제 후 재로그인) -> `token` 필수
![img/img_8.png](img/img_8.png)

## Project Git 삭제 -> 실제 폴더에서도 `.git` 폴더(숨김) 삭제
![img/img_9.png](img/img_9.png)
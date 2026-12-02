# Spring Boot: 코드 레벨 아키텍처 오후 자습 모범 답안

codeit Spring 백엔드 17기 "Spring Boot: 코드 레벨 아키텍처" 토픽의 오후 자습(12/7 17:00~19:00) 모범 답안입니다. 수강생용 교안의 "9. 오후 자습(1): 노트 앱을 Spring Boot로 옮기고 환경별로 실행하기" 페이지의 마지막 상태와 같습니다.

- Spring Initializr에서 Gradle - Groovy, Java 21, Spring Boot 4.1.x, Group `com.codeit`, Artifact `note`, Configuration YAML, 의존성 Lombok과 Spring Web을 고른 프로젝트입니다.
- 답안을 만들 때 Boot 4.1.2로 빌드하고 실행해 아래 결과를 확인했습니다. 4.1.x 안에서는 결과가 같습니다.
- 이 노트 앱은 다음 날 Spring Beans 토픽의 오후 자습(1), (2)에서 이어서 씁니다. 그 답안은 [spring-beans-practice-answer](https://github.com/AydenCha/spring-beans-practice-answer)에 있습니다.

## 파일 구성

| 파일 | 실습 | 내용 |
| --- | --- | --- |
| `src/main/java/com/codeit/note/domain/Note.java` | 2 | 노트 도메인 |
| `src/main/java/com/codeit/note/repository/NoteRepository.java` | 2 | 저장소 인터페이스 |
| `src/main/java/com/codeit/note/repository/jcf/JcfNoteRepository.java` | 2, 3 | `HashMap`에 저장하는 구현체. 실습 3에서 `@Repository`를 붙입니다 |
| `src/main/java/com/codeit/note/service/NoteService.java` | 2 | 서비스 인터페이스 |
| `src/main/java/com/codeit/note/service/basic/BasicNoteService.java` | 2, 3, 4 | 생성자로 저장소를 받는 구현체. 실습 3에서 `@Service`, 실습 4에서 로그 두 줄을 더합니다 |
| `src/main/java/com/codeit/note/NoteApplication.java` | 3 | 컨테이너에서 `getBean()`으로 서비스를 꺼내 사용 |
| `src/main/resources/static/index.html` | 4 | 서버가 켜졌는지 브라우저로 확인하는 정적 페이지 |
| `src/main/resources/application.yaml` | 4 | 공통 설정. 애플리케이션 이름과 기본 프로필(dev) |
| `src/main/resources/application-dev.yaml` | 4 | 개발 환경. 포트 8080, 공통 경로 `/dev`, `com.codeit.note` 패키지 로그 레벨 DEBUG |
| `src/main/resources/application-prod.yaml` | 4 | 운영 환경. 포트 9090, 로그 레벨 WARN |

## 실행 방법

```shell
./gradlew clean build
java -jar build/libs/note-0.0.1-SNAPSHOT.jar
```

Windows에서는 `gradlew.bat clean build`로 빌드합니다. PowerShell에서 `-D` 옵션을 쓸 때는 `java "-Dspring.profiles.active=prod" -jar build/libs/note-0.0.1-SNAPSHOT.jar`처럼 따옴표로 감쌉니다.

## 실습 4 결과

콘솔에는 모든 경우에 `[노트 목록] 2개`가 출력됩니다.

| 번호 | 실행 명령 | 적용된 프로필 | 접속 주소 | BasicNoteService 로그 |
| --- | --- | --- | --- | --- |
| 1 | `java -jar build/libs/note-0.0.1-SNAPSHOT.jar` | dev | http://localhost:8080/dev/ | DEBUG 2줄, INFO 2줄 |
| 2 | `java -jar build/libs/note-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod` | prod | http://localhost:9090/ | 없음 |
| 3 | `java -jar build/libs/note-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod --server.port=7070` | prod | http://localhost:7070/ | 없음 |
| 4 | `java -Dspring.profiles.active=prod -jar build/libs/note-0.0.1-SNAPSHOT.jar` | prod | http://localhost:9090/ | 없음 |
| 5 | `java -jar build/libs/note-0.0.1-SNAPSHOT.jar -spring.profiles.active=prod` | dev | http://localhost:8080/dev/ | DEBUG 2줄, INFO 2줄 |

- 3번: 명령행 인자가 jar 안 설정 파일보다 우선하므로 application-prod.yaml의 9090 대신 7070이 적용됩니다.
- 4번: `-D`로 준 자바 시스템 프로퍼티도 jar 안 설정 파일보다 우선합니다. 2번과 결과가 같습니다.
- 5번: 하이픈이 하나면 Spring Boot가 설정 값으로 읽지 않습니다. 그래서 application.yaml의 기본 프로필 dev가 그대로 적용됩니다.
- `[노트 목록]` 줄은 다섯 경우 모두 출력됩니다. `System.out.println`은 로그 레벨 설정과 관계없이 출력되기 때문입니다.
- dev로 실행했을 때 http://localhost:8080/ 으로 들어가면 404 화면이 나옵니다. 모든 주소 앞에 `/dev`가 붙었기 때문입니다.

## 자율실습: jar 밖 설정 파일

실행하는 폴더(프로젝트 폴더)에 `config/application.yaml`을 만들고 `server.port: 9999`만 적은 뒤 실행합니다.

| 실행 명령 | 포트 |
| --- | --- |
| `java -jar build/libs/note-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod` | 9999 |
| `java -jar build/libs/note-0.0.1-SNAPSHOT.jar` | 9999 (공통 경로는 그대로 `/dev`) |
| `java -jar build/libs/note-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod --server.port=7070` | 7070 |

jar 밖 설정 파일은 jar 안 설정 파일보다 우선하고, 명령행 인자보다는 뒤입니다. 확인이 끝나면 `config` 폴더를 지웁니다. 이 저장소의 `.gitignore`에는 `config/`를 넣어 두었습니다.

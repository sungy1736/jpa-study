# jpa-study

JPA 기본 학습 기록 (섹션별 커밋)

## 환경
- Java 21
- Hibernate 7.4.1 (Jakarta Persistence 3.2, `jakarta.persistence.*`)
- H2 Database (서버 모드: `jdbc:h2:tcp://localhost/~/test`)

## 다른 PC에서 이어서 작업하기

### 처음 한 번
1. 저장소 받기
   ```bash
   git clone https://github.com/sungy1736/jpa-study.git
   ```
2. IntelliJ에서 **File → Open** → 클론한 폴더의 `pom.xml` 선택 → **Open as Project**
3. **File → Project Structure → Project → SDK**를 Java 21로 지정
4. H2 설치 후 실행
   - `pom.xml`의 H2 버전과 설치한 H2 버전을 맞출 것
   - 처음엔 `jdbc:h2:~/test`로 접속해 DB 파일 생성 → 이후 `jdbc:h2:tcp://localhost/~/test`로 접속

### 작업 시작 전 / 끝난 후
```bash
git pull      # 시작 전: 최신 내용 받기
git add .
git commit -m "섹션 N: 내용"
git push      # 끝난 후: 올리기
```

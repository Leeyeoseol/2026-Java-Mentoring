# 2026 Java Mentoring

[2026-Java-Mentoring Repository](https://github.com/Leeyeoseol/2026-Java-Mentoring)

자바 멘토링 문제 풀이 저장소입니다.

---

# 1. 준비하기

## 1) 작업할 폴더 만들기

원하는 위치에 작업할 폴더를 생성합니다.

예시

```
Java-Mentoring
```

---

## 2) VS Code에서 폴더 열기

VS Code 실행

↓

`File`

↓

`Open Folder`

↓

생성한 폴더 선택

---

## 3) 터미널 열기

VS Code 상단 메뉴

```
Terminal
```

↓

```
New Terminal
```

또는

```
Ctrl + Shift + `
```

---

## 4) 저장소 Clone 하기

멘토가 제공한 GitHub 저장소 링크를 사용합니다.

```bash
git clone https://github.com/Leeyeoseol/2026-Java-Mentoring.git
```

Clone이 완료되면 저장소 폴더가 생성됩니다.

---

## 5) 저장소 폴더 이동

```bash
cd 2026-Java-Mentoring
```

---

# 2. 문제 풀이하기

## 1) 본인 폴더로 이동

자신의 이름 폴더로 이동합니다.

예시

```bash
cd hyomin100731
```

또는

```bash
cd yena0208
```

---

## 2) Java 파일 작성

문제 번호에 맞게 Java 파일을 생성합니다.

파일 이름 형식:

```
Problem01.java
Problem02.java
Problem03.java
```

예시

```
hyomin100731

├── Problem01.java
├── Problem02.java
└── Problem03.java
```

규칙

- 문제 하나당 Java 파일 하나 작성
- 문제 번호와 파일 번호 맞추기
- 본인 폴더에서만 작업하기

---

# 3. GitHub에 업로드하기

문제 풀이가 끝난 후 GitHub에 업로드합니다.

현재 위치가 본인 폴더인지 확인합니다.

예시

```
2026-Java-Mentoring/hyomin100731
```

---

## 1) 변경사항 확인

```bash
git status
```

---

## 2) 파일 추가

```bash
git add .
```

---

## 3) Commit

Commit 메시지는 아래 형식을 사용합니다.

```
이름 / 문제번호 / 날짜
```

예시

```bash
git commit -m "전효민 / Problem01 / 20261216"
```

---

## 4) Push

```bash
git push origin master
```

Push 완료 후 GitHub에서 정상적으로 업로드되었는지 확인합니다.

---

# 4. 전체 작업 순서

```
작업 폴더 생성

↓

VS Code에서 열기

↓

터미널 실행

↓

git clone 링크

↓

cd 2026-Java-Mentoring

↓

cd 본인폴더

↓

Problem01.java 작성

↓

git add .

↓

git commit -m "커밋 메시지"

↓

git push origin main
```

---

# 5. 주의사항

- 반드시 본인 폴더에서 작업하기
- 다른 사람 폴더 수정하지 않기
- Java 파일 이름 규칙 지키기
- 문제 풀이 후 저장(Ctrl + S) 확인하기
- Push 전에 코드 실행 확인하기
- AI 코드를 사용할 경우 이해한 후 사용하기

---

# 6. 오류 발생 시

## Push 오류

오류 예시

```
rejected
```

해결:

```bash
git pull origin main
```

이후 다시:

```bash
git push origin main
```

---

## Commit 오류

오류 예시

```
nothing to commit
```

의미:

변경된 파일이 없습니다.

확인:

- 파일 저장 여부 확인
- 파일 수정 여부 확인
- `git status` 확인

---

## 충돌 발생

Git 충돌이 발생하면 혼자 해결하지 말고 멘토에게 알려주세요.

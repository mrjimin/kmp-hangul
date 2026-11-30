# kmp-hangul

Kotlin Multiplatform 한글 유틸리티 라이브러리입니다. 외부 의존성이 없는 순수 Kotlin이고, 자모 분해·초성 검색·조사 처리·영타 변환·숫자 읽기·발음·로마자 변환을 지원합니다.

> 개발 초기 단계입니다. 현재 타겟은 JVM이고, 이후 JS / Android / iOS를 추가할 예정입니다.

## 기능

```kotlin
// 자모 분해
"닭".toJamo()  // ㄷㅏㄹㄱ
"한글".choseong() // ㅎㄱ

// 검색: 초성, 입력 중인 글자, 영타를 한 번에
"바나나".smartContains("ㅂㄴㄴ") // true
"딸기".smartContains("딸") // true
"코틀린".smartContains("zhxm") // true

// 조사: 한글, 숫자, 영문 모두 지원
"사과".withJosa(Josa.EUL_REUL) // 사과를
"서울".withJosa(Josa.EURO_RO) // 서울로 (ㄹ 받침 예외)
"Kotlin".withJosa(Josa.EUN_NEUN) // Kotlin은
"10".withJosa(Josa.EUL_REUL) // 10을 (십)

// 영타 <-> 한글
"zhxmffls".qwertyToHangul() // 코틀린
"한글".hangulToQwerty() // gksrmf

// 숫자 <-> 한글
12500.toHangul() // 일만이천오백
"이억오천만".parseHangulNumber() // 250000000

// 발음과 로마자
"국물".pronounce() // 궁물
"신라".romanize() // silla

// 한글 입력기 (오토마타)
val composer = HangulComposer()
"ㅎㅏㄴㄱㅡㄹ".forEach { composer.append(it) }
composer.text // 한글
```

## 패키지

| 패키지 | 내용 |
|---|---|
| `jamo` | 음절 분해/조합, 정규화(NFC/NFD) |
| `composer` | 자모를 입력받아 음절로 조합하는 오토마타 |
| `keyboard` | 두벌식 영타 <-> 한글 |
| `search` | 초성 검색, 스마트 검색 |
| `josa` | 조사 선택, 받침 판별 |
| `number` | 숫자 <-> 한글 읽기 |
| `phonetic` | 표준 발음 변환 |
| `romanize` | 국어의 로마자 표기법 |

## 예제 실행

```bash
./gradlew :example:run
```

## 테스트

```bash
./gradlew :hangul:jvmTest
```

## 한계

- 영문 조사 판별은 발음 기반 휴리스틱이라 틀릴 수 있습니다. (예: Git → 깃)
- 발음 변환은 형태소 정보가 필요한 예외(사이시옷, ㄴ첨가 등)를 다루지 않습니다.

## 로드맵

- [ ] JS / Android / iOS 타겟
- [ ] KDoc
- [ ] Maven Central 배포

## License

kiwi-flow is licensed under the [MIT](LICENSE).
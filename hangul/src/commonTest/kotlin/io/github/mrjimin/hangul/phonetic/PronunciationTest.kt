package io.github.mrjimin.hangul.phonetic

import io.github.mrjimin.hangul.jamo.Hangul
import io.github.mrjimin.hangul.jamo.HangulNormalizer
import io.github.mrjimin.hangul.romanize.romanize
import kotlin.test.Test
import kotlin.random.Random
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PronunciationTest {
    @Test
    fun `글자 끝의 받침은 대표음으로 소리 난다`() {
        assertEquals("옫", "옷".pronounce())
        assertEquals("박", "밖".pronounce())
        assertEquals("갑", "값".pronounce())
        assertEquals("꼳", "꽃".pronounce())
        assertEquals("부억", "부엌".pronounce())
        assertEquals("압", "앞".pronounce())
        assertEquals("닥", "닭".pronounce())
        assertEquals("읍", "읊".pronounce())
    }

    @Test
    fun `받침 뒤에 모음이 오면 다음 글자로 넘어가 소리 난다`() {
        assertEquals("으막", "음악".pronounce())
        assertEquals("한구거", "한국어".pronounce())
        assertEquals("바블", "밥을".pronounce())
        assertEquals("오시", "옷이".pronounce())
        assertEquals("꼬치", "꽃이".pronounce())
        assertEquals("부어키", "부엌이".pronounce())
        assertEquals("아프로", "앞으로".pronounce())
    }

    @Test
    fun `겹받침 뒤에 모음이 오면 뒤 자음만 넘어간다`() {
        assertEquals("달기", "닭이".pronounce())
        assertEquals("일거", "읽어".pronounce())
        assertEquals("안자", "앉아".pronounce())
        assertEquals("할타", "핥아".pronounce())
        assertEquals("을퍼", "읊어".pronounce())
        assertEquals("살미", "삶이".pronounce())
        assertEquals("갑씨", "값이".pronounce())
        assertEquals("목씨", "몫이".pronounce())
    }

    @Test
    fun `이응 받침은 연음하지 않는다`() {
        assertEquals("강아지", "강아지".pronounce())
    }

    @Test
    fun `ㅎ 받침은 모음 앞에서 소리 나지 않는다`() {
        assertEquals("조아", "좋아".pronounce())
        assertEquals("마니", "많이".pronounce())
        assertEquals("시러", "싫어".pronounce())
    }

    @Test
    fun `ㄷ ㅌ 뒤에 이가 오면 구개음화가 일어난다`() {
        assertEquals("구지", "굳이".pronounce())
        assertEquals("가치", "같이".pronounce())
        assertEquals("해도지", "해돋이".pronounce())
        assertEquals("바치", "밭이".pronounce())
        assertEquals("끄치", "끝이".pronounce())
        assertEquals("부치다", "붙이다".pronounce())
    }

    @Test
    fun `ㄱ ㄷ ㅂ 뒤에 ㄴ ㅁ이 오면 비음이 된다`() {
        assertEquals("궁물", "국물".pronounce())
        assertEquals("멍는", "먹는".pronounce())
        assertEquals("밤물", "밥물".pronounce())
        assertEquals("단는", "닫는".pronounce())
        assertEquals("온만", "옷만".pronounce())
        assertEquals("잉는", "읽는".pronounce())
    }

    @Test
    fun `ㅁ ㅇ ㄱ ㅂ 뒤의 ㄹ은 ㄴ으로 소리 난다`() {
        assertEquals("종노", "종로".pronounce())
        assertEquals("동닙", "독립".pronounce())
        assertEquals("혐녁", "협력".pronounce())
        assertEquals("심니", "심리".pronounce())
        assertEquals("침냑", "침략".pronounce())
    }

    @Test
    fun `ㄴ과 ㄹ이 만나면 유음화가 일어난다`() {
        assertEquals("실라", "신라".pronounce())
        assertEquals("칼랄", "칼날".pronounce())
        assertEquals("날로", "난로".pronounce())
        assertEquals("설랄", "설날".pronounce())
        assertEquals("달른", "닳는".pronounce())
    }

    @Test
    fun `ㄱ ㄷ ㅂ 뒤의 평음은 된소리로 소리 난다`() {
        assertEquals("학꾜", "학교".pronounce())
        assertEquals("국빱", "국밥".pronounce())
        assertEquals("읻따", "있다".pronounce())
        assertEquals("꼳따", "꽂다".pronounce())
        assertEquals("입꼬", "입고".pronounce())
        assertEquals("갑또", "값도".pronounce())
        assertEquals("닥또", "닭도".pronounce())
    }

    @Test
    fun `용언 어간의 겹받침 뒤 어미는 된소리로 소리 난다`() {
        assertEquals("말께", "맑게".pronounce())
        assertEquals("일꼬", "읽고".pronounce())
        assertEquals("널따", "넓다".pronounce())
        assertEquals("안꼬", "앉고".pronounce())
        assertEquals("점찌", "젊지".pronounce())
        assertEquals("훌쏘", "훑소".pronounce())
    }

    @Test
    fun `ㅎ과 평음이 만나면 거센소리가 된다`() {
        assertEquals("조타", "좋다".pronounce())
        assertEquals("노코", "놓고".pronounce())
        assertEquals("조치", "좋지".pronounce())
        assertEquals("안타", "않다".pronounce())
        assertEquals("실타", "싫다".pronounce())
        assertEquals("올치", "옳지".pronounce())
    }

    @Test
    fun `평음과 ㅎ이 만나도 거센소리가 된다`() {
        assertEquals("구콰", "국화".pronounce())
        assertEquals("이팍", "입학".pronounce())
        assertEquals("마텽", "맏형".pronounce())
        assertEquals("안치다", "앉히다".pronounce())
        assertEquals("일키다", "읽히다".pronounce())
        assertEquals("널피다", "넓히다".pronounce())
        assertEquals("오타고", "옷하고".pronounce())
    }

    @Test
    fun `ㅎ 뒤에 시옷이 오면 쌍시옷이 된다`() {
        assertEquals("노쏘", "놓소".pronounce())
        assertEquals("안쏘", "않소".pronounce())
        assertEquals("다쏘", "닿소".pronounce())
    }

    @Test
    fun `ㅎ 뒤에 ㄴ이 오면 비음화된다`() {
        assertEquals("논네", "놓네".pronounce())
        assertEquals("안네", "않네".pronounce())
    }

    @Test
    fun `한글이 아닌 문자는 그대로 두고 띄어쓰기를 넘어 연음하지 않는다`() {
        assertEquals("Hello 궁물!", "Hello 국물!".pronounce())
        assertEquals("국 물", "국 물".pronounce())
        assertEquals("", "".pronounce())
    }

    @Test
    fun `된소리되기를 끌 수 있다`() {
        assertEquals("학교", "학교".pronounce(tensification = false))
        assertEquals("국밥", "국밥".pronounce(tensification = false))
        assertEquals("말게", "맑게".pronounce(tensification = false))
        assertEquals("궁물", "국물".pronounce(tensification = false))
    }

    @Test
    fun `조합형 자모로 된 입력도 처리한다`() {
        assertEquals("궁물", HangulNormalizer.nfd("국물").pronounce())
    }

    @Test
    fun `객체로도 같은 결과를 얻는다`() {
        assertEquals("궁물", Pronunciation.pronounce("국물"))
    }

    @Test
    fun `임의의 음절 열에서도 예외 없이 같은 길이의 음절로 소리 난다`() {
        val random = Random(20261130)
        repeat(20_000) {
            val length = random.nextInt(1, 7)
            val text = buildString {
                repeat(length) { append((Hangul.SYLLABLE_FIRST + random.nextInt(11172)).toChar()) }
            }
            val result = text.pronounce()
            assertEquals(length, result.length, text)
            assertTrue(result.all { Hangul.isSyllable(it) }, text)
            assertTrue(text.romanize().isNotEmpty(), text)
        }
    }
}

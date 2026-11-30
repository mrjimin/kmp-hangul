package io.github.mrjimin.hangul.jamo

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class HangulTest {
    @Test
    fun `자모 테이블 크기가 맞다`() {
        assertEquals(19, Hangul.CHOSEONG.length)
        assertEquals(21, Hangul.JUNGSEONG.length)
        assertEquals(27, Hangul.JONGSEONG.length)
    }

    @Test
    fun `음절을 초성 중성 종성으로 분해한다`() {
        assertEquals(Syllable('ㄱ', 'ㅏ', null), Hangul.decompose('가'))
        assertEquals(Syllable('ㅎ', 'ㅏ', 'ㄴ'), Hangul.decompose('한'))
        assertEquals(Syllable('ㄷ', 'ㅏ', 'ㄺ'), Hangul.decompose('닭'))
        assertEquals(Syllable('ㅎ', 'ㅣ', 'ㅎ'), Hangul.decompose('힣'))
    }

    @Test
    fun `한글 음절이 아니면 분해 결과가 null이다`() {
        assertNull(Hangul.decompose('A'))
        assertNull(Hangul.decompose('ㄱ'))
        assertNull(Hangul.decompose('1'))
    }

    @Test
    fun `초성 중성 종성으로 음절을 조합한다`() {
        assertEquals('가', Hangul.compose('ㄱ', 'ㅏ'))
        assertEquals('한', Hangul.compose('ㅎ', 'ㅏ', 'ㄴ'))
        assertEquals('닭', Hangul.compose('ㄷ', 'ㅏ', 'ㄺ'))
    }

    @Test
    fun `유효하지 않은 자모는 조합할 수 없다`() {
        assertNull(Hangul.compose('A', 'ㅏ'))
        assertNull(Hangul.compose('ㄱ', 'A'))
        assertNull(Hangul.compose('ㄱ', 'ㅏ', 'ㄸ'))
    }

    @Test
    fun `가에서 힣까지 11172자를 분해하고 다시 조합하면 원본과 같다`() {
        var count = 0
        for (code in Hangul.SYLLABLE_FIRST..Hangul.SYLLABLE_LAST) {
            val char = code.toChar()
            val s = Hangul.decompose(char) ?: error("분해 실패: U+${code.toString(16)}")
            assertEquals(char, Hangul.compose(s.choseong, s.jungseong, s.jongseong))
            count++
        }
        assertEquals(11172, count)
    }

    @Test
    fun `자모 종류를 판별한다`() {
        assertTrue(Hangul.isChoseong('ㄱ'))
        assertFalse(Hangul.isChoseong('ㄳ'))
        assertTrue(Hangul.isJungseong('ㅘ'))
        assertTrue(Hangul.isJongseong('ㄳ'))
        assertFalse(Hangul.isJongseong('ㄸ'))
        assertTrue(Hangul.isConsonant('ㄳ'))
        assertTrue(Hangul.isVowel('ㅢ'))
        assertFalse(Hangul.isVowel('ㄱ'))
        assertTrue(Hangul.isSyllable('한'))
        assertFalse(Hangul.isSyllable('A'))
    }

    @Test
    fun `음절 객체를 문자로 되돌린다`() {
        assertEquals('한', Syllable('ㅎ', 'ㅏ', 'ㄴ').toChar())
    }
}

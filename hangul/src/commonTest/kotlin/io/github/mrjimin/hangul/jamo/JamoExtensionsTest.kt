package io.github.mrjimin.hangul.jamo

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class JamoExtensionsTest {
    @Test
    fun `겹받침을 풀어서 자모로 분해한다`() {
        assertEquals("ㄷㅏㄹㄱ", "닭".toJamo())
        assertEquals("ㄱㅏㅂㅅ", "값".toJamo())
        assertEquals("ㅇㅣㄹㄱ", "읽".toJamo())
    }

    @Test
    fun `겹모음을 풀어서 자모로 분해한다`() {
        assertEquals("ㄱㅗㅏ", "과".toJamo())
        assertEquals("ㅇㅗㅐ", "왜".toJamo())
        assertEquals("ㅇㅡㅣ", "의".toJamo())
    }

    @Test
    fun `문장 전체를 자모로 분해한다`() {
        assertEquals("ㅎㅏㄴㄱㅡㄹ", "한글".toJamo())
    }

    @Test
    fun `한글이 아닌 문자는 그대로 둔다`() {
        assertEquals("Hi ㅎㅏㄴ!", "Hi 한!".toJamo())
        assertEquals("", "".toJamo())
    }

    @Test
    fun `쌍자음은 분해하지 않는다`() {
        assertEquals("ㄲㅏㅆ", "깠".toJamo())
    }

    @Test
    fun `문자 확장 함수가 음절 여부와 분해를 알려준다`() {
        assertTrue('한'.isHangulSyllable())
        assertFalse('a'.isHangulSyllable())
        assertEquals(Syllable('ㅎ', 'ㅏ', 'ㄴ'), '한'.decompose())
        assertNull('a'.decompose())
    }
}

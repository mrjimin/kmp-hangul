package io.github.mrjimin.hangul.search

import io.github.mrjimin.hangul.jamo.HangulNormalizer
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class HangulSearchTest {
    @Test
    fun `초성으로 검색한다`() {
        assertTrue("바나나".smartContains("ㅂㄴㄴ"))
        assertTrue("사과 바나나".smartContains("ㅂㄴㄴ"))
        assertFalse("사과".smartContains("ㅂㄴㄴ"))
    }

    @Test
    fun `입력 중인 마지막 글자는 받침이 없어도 일치한다`() {
        assertTrue("한글".smartContains("하"))
        assertTrue("한글".smartContains("한그"))
        assertTrue("한글".smartContains("한ㄱ"))
    }

    @Test
    fun `마지막 글자의 받침이 다르면 일치하지 않는다`() {
        assertFalse("한글".smartContains("항"))
        assertFalse("한글".smartContains("하글"))
    }

    @Test
    fun `겹받침의 앞 자음까지만 입력해도 일치한다`() {
        assertTrue("읽다".smartContains("일"))
        assertTrue("닭".smartContains("달"))
    }

    @Test
    fun `겹모음의 앞 모음까지만 입력해도 일치한다`() {
        assertTrue("와".smartContains("오"))
        assertFalse("오".smartContains("와"))
    }

    @Test
    fun `마지막이 아닌 글자는 정확히 일치해야 한다`() {
        assertFalse("한글".smartContains("하글ㅇ"))
        assertFalse("가나다".smartContains("가라다"))
    }

    @Test
    fun `영타로 검색한다`() {
        assertTrue("코틀린".smartContains("zhxmffls"))
        assertTrue("한글".smartContains("gksrmf"))
        assertTrue("한글".smartContains("gks"))
        assertFalse("한글".smartContains("zhx"))
    }

    @Test
    fun `영문은 기본적으로 대소문자를 구분하지 않는다`() {
        assertTrue("Kotlin 한글".smartContains("kot"))
        assertTrue("Kotlin".smartContains("KOT"))
    }

    @Test
    fun `대소문자 구분을 켤 수 있다`() {
        assertFalse("Kotlin".smartContains("KOT", ignoreCase = false))
        assertTrue("Kotlin".smartContains("Kot", ignoreCase = false))
    }

    @Test
    fun `조합형 자모로 된 본문도 검색된다`() {
        assertTrue(HangulNormalizer.nfd("한글").smartContains("한"))
        assertTrue("한글".smartContains(HangulNormalizer.nfd("한")))
    }

    @Test
    fun `빈 검색어는 항상 일치한다`() {
        assertTrue("한글".smartContains(""))
        assertTrue("".smartContains(""))
    }

    @Test
    fun `접두 검색은 처음부터 일치해야 한다`() {
        assertTrue("한글나라".smartStartsWith("ㅎㄱ"))
        assertTrue("한글나라".smartStartsWith("한그"))
        assertFalse("한글나라".smartStartsWith("ㄱㄴ"))
        assertTrue("한글나라".smartStartsWith("gksrmf"))
    }

    @Test
    fun `검색 객체로도 같은 결과를 얻는다`() {
        assertTrue(HangulSearch.contains("한글", "ㅎㄱ"))
        assertTrue(HangulSearch.startsWith("한글", "하"))
    }
}

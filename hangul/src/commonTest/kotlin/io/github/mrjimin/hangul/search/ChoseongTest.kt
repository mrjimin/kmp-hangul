package io.github.mrjimin.hangul.search

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ChoseongTest {
    @Test
    fun `문자열에서 초성을 뽑는다`() {
        assertEquals("ㅎㄱ", "한글".choseong())
        assertEquals("ㅅㄱ", "사과".choseong())
        assertEquals("ㄱㄱㄲ", "가각꽃".choseong())
    }

    @Test
    fun `한글이 아닌 문자는 초성 추출에서 그대로 둔다`() {
        assertEquals("ㅎㄱ ABC 123", "한글 ABC 123".choseong())
        assertEquals("", "".choseong())
    }

    @Test
    fun `초성으로 포함 여부를 검색한다`() {
        assertTrue("한글나라".containsChoseong("ㅎㄱ"))
        assertTrue("한글나라".containsChoseong("ㄱㄴ"))
        assertTrue("한글나라".containsChoseong("ㄴㄹ"))
        assertFalse("한글나라".containsChoseong("ㄴㄱ"))
    }

    @Test
    fun `초성과 완성된 글자를 섞어서 검색한다`() {
        assertTrue("한글나라".containsChoseong("글ㄴ"))
        assertFalse("한글나라".containsChoseong("라ㄴ"))
    }

    @Test
    fun `빈 검색어는 항상 일치한다`() {
        assertTrue("한글".containsChoseong(""))
        assertTrue("".containsChoseong(""))
    }

    @Test
    fun `검색어가 본문보다 길면 일치하지 않는다`() {
        assertFalse("한".containsChoseong("ㅎㄱ"))
    }

    @Test
    fun `한글이 없으면 초성 검색에 일치하지 않는다`() {
        assertFalse("ABC".containsChoseong("ㄱ"))
    }

    @Test
    fun `쌍자음 초성은 쌍자음 음절에만 일치한다`() {
        assertTrue("꽃".containsChoseong("ㄲ"))
        assertFalse("고".containsChoseong("ㄲ"))
    }

    @Test
    fun `초성으로 시작하는지 검색한다`() {
        assertTrue("한글나라".startsWithChoseong("ㅎㄱ"))
        assertFalse("한글나라".startsWithChoseong("ㄱㄴ"))
        assertTrue("한글".startsWithChoseong(""))
        assertFalse("한".startsWithChoseong("ㅎㄱ"))
    }
}

package io.github.mrjimin.hangul.josa

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BatchimTest {
    @Test
    fun `한글 받침을 판별한다`() {
        assertTrue("책".hasBatchim())
        assertFalse("사과".hasBatchim())
        assertEquals('ㄺ', "닭".lastBatchim())
        assertEquals('ㄹ', "서울".lastBatchim())
    }

    @Test
    fun `숫자는 읽는 소리로 받침을 판별한다`() {
        assertEquals('ㅇ', "0".lastBatchim()) // 영
        assertEquals('ㄹ', "1".lastBatchim()) // 일
        assertEquals(null, "2".lastBatchim()) // 이
        assertEquals('ㅁ', "3".lastBatchim()) // 삼
        assertEquals(null, "4".lastBatchim()) // 사
        assertEquals(null, "5".lastBatchim()) // 오
        assertEquals('ㄱ', "6".lastBatchim()) // 육
        assertEquals('ㄹ', "7".lastBatchim()) // 칠
        assertEquals('ㄹ', "8".lastBatchim()) // 팔
        assertEquals(null, "9".lastBatchim()) // 구
    }

    @Test
    fun `끝자리 0은 십 백 천 만 억으로 읽는다`() {
        assertEquals('ㅂ', "10".lastBatchim())
        assertEquals('ㅂ', "20".lastBatchim())
        assertEquals('ㄱ', "100".lastBatchim())
        assertEquals('ㄴ', "1000".lastBatchim())
        assertEquals('ㄴ', "10000".lastBatchim())
        assertEquals('ㄴ', "100000".lastBatchim()) // 십만
        assertEquals('ㄱ', "100000000".lastBatchim()) // 일억
        assertEquals(null, "1000000000000".lastBatchim()) // 일조
        assertEquals('ㅇ', "10000000000000000".lastBatchim()) // 일경
    }

    @Test
    fun `쉼표가 있어도 숫자를 읽는다`() {
        assertEquals('ㄴ', "1,000".lastBatchim())
        assertEquals('ㄴ', "10,000".lastBatchim())
        assertEquals('ㅁ', "1,003".lastBatchim())
    }

    @Test
    fun `영문 단어는 발음 휴리스틱으로 판별한다`() {
        assertTrue("Kotlin".hasBatchim())
        assertTrue("Python".hasBatchim())
        assertTrue("Spring".hasBatchim())
        assertTrue("Kotlin".lastBatchim() == 'ㄴ')
        assertEquals('ㅇ', "Spring".lastBatchim())
        assertFalse("Java".hasBatchim())
        assertFalse("Swift".hasBatchim())
    }

    @Test
    fun `대문자 약어는 알파벳 이름으로 읽는다`() {
        assertEquals('ㄹ', "SQL".lastBatchim()) // 에스큐엘
        assertEquals('ㅁ', "JVM".lastBatchim()) // 제이브이엠
        assertEquals('ㄹ', "VR".lastBatchim()) // 브이알
        assertEquals(null, "API".lastBatchim()) // 에이피아이
        assertEquals(null, "CPU".lastBatchim()) // 씨피유
    }

    @Test
    fun `읽을 수 있는 글자가 없으면 받침이 없다`() {
        assertFalse("".hasBatchim())
        assertFalse("...".hasBatchim())
        assertFalse("ㅋㅋ".hasBatchim())
    }

    @Test
    fun `한글과 숫자가 섞이면 마지막 글자를 기준으로 한다`() {
        assertTrue("3번".hasBatchim())
        assertTrue("제3".hasBatchim())
        assertFalse("제2".hasBatchim())
        assertTrue("iOS 17".hasBatchim())
    }
}

package io.github.mrjimin.hangul.number

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class HangulNumberTest {
    @Test
    fun `작은 수를 한글로 읽는다`() {
        assertEquals("영", 0.toHangul())
        assertEquals("일", 1.toHangul())
        assertEquals("십", 10.toHangul())
        assertEquals("십일", 11.toHangul())
        assertEquals("이십", 20.toHangul())
        assertEquals("백", 100.toHangul())
        assertEquals("백일", 101.toHangul())
        assertEquals("백십일", 111.toHangul())
        assertEquals("천", 1000.toHangul())
        assertEquals("천이백삼십사", 1234.toHangul())
        assertEquals("사십이", 42.toHangul())
    }

    @Test
    fun `만 이상의 수는 단위 앞에 일을 붙여 읽는다`() {
        assertEquals("일만", 10_000.toHangul())
        assertEquals("일만이천오백", 12_500.toHangul())
        assertEquals("이만", 20_000.toHangul())
        assertEquals("백만", 1_000_000.toHangul())
        assertEquals("일억", 100_000_000.toHangul())
        assertEquals("십억", 1_000_000_000.toHangul())
        assertEquals("일억이천삼백사십오만육천칠백팔십구", 123_456_789.toHangul())
        assertEquals("일조", 1_000_000_000_000L.toHangul())
    }

    @Test
    fun `비어 있는 자리는 건너뛴다`() {
        assertEquals("일만일", 10_001.toHangul())
        assertEquals("일억일", 100_000_001.toHangul())
        assertEquals("일억일만", 100_010_000.toHangul())
    }

    @Test
    fun `경 단위까지 읽는다`() {
        assertEquals("일경", 10_000_000_000_000_000L.toHangul())
        assertEquals(
            "구백이십이경삼천삼백칠십이조삼백육십팔억오천사백칠십칠만오천팔백칠",
            Long.MAX_VALUE.toHangul(),
        )
    }

    @Test
    fun `음수는 마이너스를 붙인다`() {
        assertEquals("마이너스 삼십오", (-35).toHangul())
        assertEquals("마이너스 일", (-1).toHangul())
        assertEquals(
            "마이너스 구백이십이경삼천삼백칠십이조삼백육십팔억오천사백칠십칠만오천팔백팔",
            Long.MIN_VALUE.toHangul(),
        )
    }

    @Test
    fun `자리마다 띄어 읽을 수 있다`() {
        assertEquals("일만 이천오백", 12_500.toHangul(spaced = true))
        assertEquals("일억 이천삼백사십오만 육천칠백팔십구", 123_456_789.toHangul(spaced = true))
        assertEquals("일억 일", 100_000_001.toHangul(spaced = true))
    }

    @Test
    fun `한글로 쓴 수를 숫자로 바꾼다`() {
        assertEquals(12_500L, "일만이천오백".parseHangulNumber())
        assertEquals(35L, "삼십오".parseHangulNumber())
        assertEquals(0L, "영".parseHangulNumber())
        assertEquals(0L, "공".parseHangulNumber())
        assertEquals(250_000_000L, "이억오천만".parseHangulNumber())
    }

    @Test
    fun `일을 생략한 단위도 읽는다`() {
        assertEquals(10_000L, "만".parseHangulNumber())
        assertEquals(10L, "십".parseHangulNumber())
        assertEquals(1000L, "천".parseHangulNumber())
        assertEquals(100_000L, "십만".parseHangulNumber())
        assertEquals(100_000_000L, "억".parseHangulNumber())
    }

    @Test
    fun `띄어쓰기와 쉼표를 무시한다`() {
        assertEquals(100_002_000L, "일억 이천".parseHangulNumber())
        assertEquals(12_500L, "일만, 이천오백".parseHangulNumber())
    }

    @Test
    fun `마이너스를 읽는다`() {
        assertEquals(-35L, "마이너스 삼십오".parseHangulNumber())
    }

    @Test
    fun `해석할 수 없는 입력은 null이다`() {
        assertNull("".parseHangulNumber())
        assertNull("abc".parseHangulNumber())
        assertNull("삼삼".parseHangulNumber())
        assertNull("마이너스".parseHangulNumber())
    }

    @Test
    fun `Long 범위를 넘으면 null이다`() {
        assertNull("구천경".parseHangulNumber())
        assertNull(
            "구백이십이경삼천삼백칠십이조삼백육십팔억오천사백칠십칠만오천팔백팔".parseHangulNumber(),
        )
    }

    @Test
    fun `읽었다가 다시 숫자로 바꾸면 원래 값이다`() {
        for (n in 0L..20_000L) {
            assertEquals(n, n.toHangul().parseHangulNumber(), "n=$n")
        }
        val samples = longArrayOf(
            99_999_999, 100_000_000, 123_456_789_012_345_678, 1_000_000_000_000L,
            10_000_000_000_000_000L, Long.MAX_VALUE, -1, -12_345,
        )
        for (n in samples) {
            assertEquals(n, n.toHangul().parseHangulNumber(), "n=$n")
        }
    }
}

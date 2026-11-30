package io.github.mrjimin.hangul.josa

import kotlin.test.Test
import kotlin.test.assertEquals

class JosaNumberTest {
    @Test
    fun `숫자 뒤에 읽는 소리에 맞는 조사가 붙는다`() {
        assertEquals("3을", "3".withJosa(Josa.EUL_REUL))
        assertEquals("2를", "2".withJosa(Josa.EUL_REUL))
        assertEquals("10을", "10".withJosa(Josa.EUL_REUL))
        assertEquals("100을", "100".withJosa(Josa.EUL_REUL))
        assertEquals("10000을", "10000".withJosa(Josa.EUL_REUL))
        assertEquals("1,000을", "1,000".withJosa(Josa.EUL_REUL))
        assertEquals("0을", "0".withJosa(Josa.EUL_REUL))
    }

    @Test
    fun `숫자 뒤의 으로 로는 ㄹ 받침 예외를 지킨다`() {
        assertEquals("7로", "7".withJosa(Josa.EURO_RO)) // 칠로
        assertEquals("8로", "8".withJosa(Josa.EURO_RO)) // 팔로
        assertEquals("1로", "1".withJosa(Josa.EURO_RO)) // 일로
        assertEquals("10으로", "10".withJosa(Josa.EURO_RO)) // 십으로
        assertEquals("3으로", "3".withJosa(Josa.EURO_RO)) // 삼으로
        assertEquals("4로", "4".withJosa(Josa.EURO_RO)) // 사로
    }

    @Test
    fun `영문 단어 뒤에도 조사가 붙는다`() {
        assertEquals("Kotlin은", "Kotlin".withJosa(Josa.EUN_NEUN))
        assertEquals("Java는", "Java".withJosa(Josa.EUN_NEUN))
        assertEquals("Spring은", "Spring".withJosa(Josa.EUN_NEUN))
        assertEquals("SQL로", "SQL".withJosa(Josa.EURO_RO))
        assertEquals("API는", "API".withJosa(Josa.EUN_NEUN))
    }

    @Test
    fun `큰 수의 단위를 올바르게 읽는다`() {
        assertEquals("1000000000000를", "1000000000000".withJosa(Josa.EUL_REUL)) // 일조
        assertEquals("100000000을", "100000000".withJosa(Josa.EUL_REUL)) // 일억
    }
}

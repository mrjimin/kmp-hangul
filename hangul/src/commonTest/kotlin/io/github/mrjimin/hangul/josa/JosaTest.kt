package io.github.mrjimin.hangul.josa

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class JosaTest {
    @Test
    fun `받침 유무에 따라 을 를을 고른다`() {
        assertEquals("사과를", "사과".withJosa(Josa.EUL_REUL))
        assertEquals("책을", "책".withJosa(Josa.EUL_REUL))
    }

    @Test
    fun `받침 유무에 따라 은 는을 고른다`() {
        assertEquals("사과는", "사과".withJosa(Josa.EUN_NEUN))
        assertEquals("책은", "책".withJosa(Josa.EUN_NEUN))
    }

    @Test
    fun `받침 유무에 따라 이 가를 고른다`() {
        assertEquals("책이", "책".withJosa(Josa.I_GA))
        assertEquals("사과가", "사과".withJosa(Josa.I_GA))
    }

    @Test
    fun `받침 유무에 따라 과 와를 고른다`() {
        assertEquals("책과", "책".withJosa(Josa.GWA_WA))
        assertEquals("사과와", "사과".withJosa(Josa.GWA_WA))
    }

    @Test
    fun `나머지 조사도 받침에 따라 고른다`() {
        assertEquals("책이랑", "책".withJosa(Josa.IRANG_RANG))
        assertEquals("사과랑", "사과".withJosa(Josa.IRANG_RANG))
        assertEquals("철수야", "철수".withJosa(Josa.A_YA))
        assertEquals("민석아", "민석".withJosa(Josa.A_YA))
        assertEquals("책이라", "책".withJosa(Josa.IRA_RA))
        assertEquals("책이에요", "책".withJosa(Josa.IEYO_YEYO))
        assertEquals("사과예요", "사과".withJosa(Josa.IEYO_YEYO))
    }

    @Test
    fun `으로 로는 ㄹ 받침을 받침 없음으로 취급한다`() {
        assertEquals("서울로", "서울".withJosa(Josa.EURO_RO))
        assertEquals("집으로", "집".withJosa(Josa.EURO_RO))
        assertEquals("학교로", "학교".withJosa(Josa.EURO_RO))
    }

    @Test
    fun `조사만 따로 돌려받는다`() {
        assertEquals("를", "사과".josa(Josa.EUL_REUL))
        assertEquals("을", "책".josa(Josa.EUL_REUL))
        assertEquals("를", Josa.EUL_REUL.pick("사과"))
    }

    @Test
    fun `문자열로 직접 지정한 조사를 고른다`() {
        assertEquals("책은", "책".withJosa("은/는"))
        assertEquals("사과는", "사과".withJosa("은/는"))
        assertEquals("서울로", "서울".withJosa("(으)로"))
        assertEquals("집으로", "집".withJosa("으로/로"))
    }

    @Test
    fun `직접 지정한 조사의 형식이 틀리면 예외가 난다`() {
        assertFailsWith<IllegalArgumentException> { "책".josa("은는") }
        assertFailsWith<IllegalArgumentException> { "책".josa("/는") }
    }

    @Test
    fun `빈 문자열은 받침이 없는 것으로 본다`() {
        assertEquals("를", "".josa(Josa.EUL_REUL))
    }

    @Test
    fun `문장부호와 괄호는 건너뛰고 마지막 글자를 본다`() {
        assertEquals("사과)를", "사과)".withJosa(Josa.EUL_REUL))
        assertEquals("책!은", "책!".withJosa(Josa.EUN_NEUN))
    }
}

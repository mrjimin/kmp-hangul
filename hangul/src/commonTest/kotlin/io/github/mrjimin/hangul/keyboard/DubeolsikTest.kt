package io.github.mrjimin.hangul.keyboard

import io.github.mrjimin.hangul.jamo.Hangul
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DubeolsikTest {
    @Test
    fun `영타를 한글로 바꾼다`() {
        assertEquals("코틀린", Dubeolsik.toHangul("zhxmffls"))
        assertEquals("한글", Dubeolsik.toHangul("gksrmf"))
        assertEquals("안녕", Dubeolsik.toHangul("dkssud"))
        assertEquals("가나다", Dubeolsik.toHangul("rkskek"))
    }

    @Test
    fun `쉬프트 키로 쌍자음과 ㅒ ㅖ를 입력한다`() {
        assertEquals("까", Dubeolsik.toHangul("Rk"))
        assertEquals("싸", Dubeolsik.toHangul("Tk"))
        assertEquals("빠", Dubeolsik.toHangul("Qk"))
        assertEquals("얘", Dubeolsik.toHangul("dO"))
        assertEquals("예", Dubeolsik.toHangul("dP"))
    }

    @Test
    fun `쉬프트로 바뀌지 않는 키는 대문자도 같은 자모다`() {
        assertEquals("한", Dubeolsik.toHangul("GKS"))
        assertEquals("한끌", Dubeolsik.toHangul("GKSRMF")) // R은 쉬프트 키(ㄲ)가 있다
    }

    @Test
    fun `공백과 숫자는 그대로 두고 조합을 끊는다`() {
        assertEquals("한글 가나다", Dubeolsik.toHangul("gksrmf rkskek"))
        assertEquals("한1글", Dubeolsik.toHangul("gks1rmf"))
    }

    @Test
    fun `한글을 영타로 바꾼다`() {
        assertEquals("gksrmf", Dubeolsik.toQwerty("한글"))
        assertEquals("zhxmffls", Dubeolsik.toQwerty("코틀린"))
        assertEquals("Rk", Dubeolsik.toQwerty("까"))
        assertEquals("ekfr", Dubeolsik.toQwerty("닭"))
        assertEquals("rhk", Dubeolsik.toQwerty("과"))
        assertEquals("rkqt", Dubeolsik.toQwerty("값"))
        assertEquals("dP", Dubeolsik.toQwerty("예"))
    }

    @Test
    fun `한글이 아닌 문자는 영타 변환에서 그대로 둔다`() {
        assertEquals("abc 123", Dubeolsik.toQwerty("abc 123"))
    }

    @Test
    fun `키와 자모를 서로 찾는다`() {
        assertEquals('ㅁ', Dubeolsik.jamoOf('a'))
        assertEquals('ㄲ', Dubeolsik.jamoOf('R'))
        assertNull(Dubeolsik.jamoOf('1'))
        assertEquals('a', Dubeolsik.keyOf('ㅁ'))
        assertEquals('R', Dubeolsik.keyOf('ㄲ'))
        assertNull(Dubeolsik.keyOf('ㄳ'))
    }

    @Test
    fun `확장 함수로도 변환한다`() {
        assertEquals("한글", "gksrmf".qwertyToHangul())
        assertEquals("gksrmf", "한글".hangulToQwerty())
    }

    @Test
    fun `가에서 힣까지 모든 음절이 영타로 바꿨다가 돌아와도 같다`() {
        for (code in Hangul.SYLLABLE_FIRST..Hangul.SYLLABLE_LAST) {
            val s = code.toChar().toString()
            assertEquals(s, Dubeolsik.toHangul(Dubeolsik.toQwerty(s)), "U+${code.toString(16)}")
        }
    }
}

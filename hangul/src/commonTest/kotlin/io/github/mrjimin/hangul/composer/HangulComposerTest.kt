package io.github.mrjimin.hangul.composer

import io.github.mrjimin.hangul.jamo.Hangul
import io.github.mrjimin.hangul.jamo.toJamo
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class HangulComposerTest {
    @Test
    fun `자모를 순서대로 입력하면 음절로 조합된다`() {
        assertEquals("한글", "ㅎㅏㄴㄱㅡㄹ".assembleJamo())
        assertEquals("가나다", "ㄱㅏㄴㅏㄷㅏ".assembleJamo())
    }

    @Test
    fun `받침 뒤에 모음이 오면 받침이 다음 글자로 넘어간다`() {
        assertEquals("가나", "ㄱㅏㄴㅏ".assembleJamo())
        assertEquals("달기", "ㄷㅏㄹㄱㅣ".assembleJamo())
        assertEquals("가아", "ㄱㅏㅇㅏ".assembleJamo())
    }

    @Test
    fun `겹받침을 입력한다`() {
        assertEquals("닭", "ㄷㅏㄹㄱ".assembleJamo())
        assertEquals("값", "ㄱㅏㅂㅅ".assembleJamo())
        assertEquals("앉", "ㅇㅏㄴㅈ".assembleJamo())
    }

    @Test
    fun `겹받침 뒤에 모음이 오면 뒤 자음만 넘어간다`() {
        assertEquals("닭이", "ㄷㅏㄹㄱㅇㅣ".assembleJamo())
        assertEquals("달기", "ㄷㅏㄹㄱㅣ".assembleJamo())
        assertEquals("갑시", "ㄱㅏㅂㅅㅣ".assembleJamo())
    }

    @Test
    fun `겹모음을 입력한다`() {
        assertEquals("와", "ㅇㅗㅏ".assembleJamo())
        assertEquals("관", "ㄱㅗㅏㄴ".assembleJamo())
        assertEquals("의", "ㅇㅡㅣ".assembleJamo())
        assertEquals("ㅘ", "ㅗㅏ".assembleJamo())
    }

    @Test
    fun `쌍자음을 입력한다`() {
        assertEquals("까", "ㄲㅏ".assembleJamo())
        assertEquals("있", "ㅇㅣㅆ".assembleJamo())
    }

    @Test
    fun `받침이 될 수 없는 자음은 새 글자를 시작한다`() {
        assertEquals("가따", "ㄱㅏㄸㅏ".assembleJamo())
    }

    @Test
    fun `이미 받침이 있을 때 겹받침이 안 되는 자음은 새 글자를 시작한다`() {
        assertEquals("강아지", "ㄱㅏㅇㅇㅏㅈㅣ".assembleJamo())
    }

    @Test
    fun `자음만 또는 모음만 연속으로 입력하면 낱자로 남는다`() {
        assertEquals("ㄱㄱ", "ㄱㄱ".assembleJamo())
        assertEquals("ㅏㄱ", "ㅏㄱ".assembleJamo())
        assertEquals("ㅏㅏ", "ㅏㅏ".assembleJamo())
    }

    @Test
    fun `공백과 한글이 아닌 문자는 조합을 끝낸다`() {
        assertEquals("한 글", "ㅎㅏㄴ ㄱㅡㄹ".assembleJamo())
        assertEquals("한1글", "ㅎㅏㄴ1ㄱㅡㄹ".assembleJamo())
    }

    @Test
    fun `조합 중인 글자와 확정된 글자를 구분한다`() {
        val composer = HangulComposer()
        composer.append("ㅎㅏㄴㄱ")
        assertEquals("ㄱ", composer.composingText)
        assertEquals("한ㄱ", composer.text)
        composer.commit()
        assertEquals("", composer.composingText)
        assertEquals("한ㄱ", composer.text)
    }

    @Test
    fun `백스페이스는 마지막 자모부터 지운다`() {
        val composer = HangulComposer().append("ㅎㅏㄴ")
        assertTrue(composer.backspace())
        assertEquals("하", composer.text)
        assertTrue(composer.backspace())
        assertEquals("ㅎ", composer.text)
        assertTrue(composer.backspace())
        assertEquals("", composer.text)
        assertFalse(composer.backspace())
    }

    @Test
    fun `백스페이스는 겹받침과 겹모음을 한 단계씩 지운다`() {
        val dak = HangulComposer().append("ㄷㅏㄹㄱ")
        dak.backspace()
        assertEquals("달", dak.text)

        val wa = HangulComposer().append("ㅇㅗㅏ")
        wa.backspace()
        assertEquals("오", wa.text)
    }

    @Test
    fun `확정된 글자는 백스페이스로 한 글자씩 지운다`() {
        val composer = HangulComposer().append("ㄱㅏㄴㅏ")
        composer.commit()
        composer.backspace()
        assertEquals("가", composer.text)
    }

    @Test
    fun `초기화하면 모두 비워진다`() {
        val composer = HangulComposer().append("ㅎㅏㄴ ㄱ")
        composer.clear()
        assertEquals("", composer.text)
    }

    @Test
    fun `겹자모 문자를 직접 입력해도 처리한다`() {
        assertEquals("값", HangulComposer().append("ㄱㅏ").append('ㅄ').toString())
    }

    @Test
    fun `가에서 힣까지 모든 음절을 자모로 풀었다가 다시 조합하면 원본과 같다`() {
        for (code in Hangul.SYLLABLE_FIRST..Hangul.SYLLABLE_LAST) {
            val s = code.toChar().toString()
            assertEquals(s, s.toJamo().assembleJamo(), "U+${code.toString(16)}")
        }
    }

    @Test
    fun `문장을 자모로 풀었다가 다시 조합하면 원본과 같다`() {
        val text = "대한민국의 수도는 서울이다 닭이 값을 읽었다"
        assertEquals(text, text.toJamo().assembleJamo())
    }
}

package io.github.mrjimin.hangul.jamo

import kotlin.test.Test
import kotlin.test.assertEquals

class HangulNormalizerTest {
    @Test
    fun `완성형 음절을 조합형 자모로 푼다`() {
        assertEquals("한", HangulNormalizer.nfd("한"))
        assertEquals("가", HangulNormalizer.nfd("가"))
    }

    @Test
    fun `조합형 자모를 완성형 음절로 합친다`() {
        assertEquals("한", HangulNormalizer.nfc("한"))
        assertEquals("가", HangulNormalizer.nfc("가"))
        assertEquals("한글", HangulNormalizer.nfc("한글"))
    }

    @Test
    fun `이미 완성형이거나 한글이 아니면 그대로 둔다`() {
        assertEquals("한글 abc 123", HangulNormalizer.nfc("한글 abc 123"))
        assertEquals("abc", HangulNormalizer.nfd("abc"))
    }

    @Test
    fun `모음이 없는 조합형 초성은 합치지 않는다`() {
        assertEquals("ᄀ", HangulNormalizer.nfc("ᄀ"))
        assertEquals("ᄀa", HangulNormalizer.nfc("ᄀa"))
    }

    @Test
    fun `가에서 힣까지 모든 음절이 nfd 후 nfc로 원래대로 돌아온다`() {
        for (code in Hangul.SYLLABLE_FIRST..Hangul.SYLLABLE_LAST) {
            val s = code.toChar().toString()
            assertEquals(s, HangulNormalizer.nfc(HangulNormalizer.nfd(s)), "U+${code.toString(16)}")
        }
    }

    @Test
    fun `조합형 자모를 호환 자모로 바꾼다`() {
        assertEquals("ㅎㅏㄴ", HangulNormalizer.toCompat("한"))
        assertEquals("ㄳ", HangulNormalizer.toCompat("ᆪ"))
        assertEquals("abc", HangulNormalizer.toCompat("abc"))
    }

    @Test
    fun `nfd 결과를 호환 자모로 바꾸면 자모 분해와 겹자모만 다르다`() {
        assertEquals("ㅎㅏㄴㄱㅡㄹ", HangulNormalizer.toCompat(HangulNormalizer.nfd("한글")))
    }
}

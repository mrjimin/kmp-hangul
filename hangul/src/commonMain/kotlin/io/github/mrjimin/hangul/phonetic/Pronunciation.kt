package io.github.mrjimin.hangul.phonetic

import io.github.mrjimin.hangul.jamo.CompoundJamo
import io.github.mrjimin.hangul.jamo.Hangul
import io.github.mrjimin.hangul.jamo.HangulNormalizer
import io.github.mrjimin.hangul.jamo.decompose
import io.github.mrjimin.hangul.jamo.isHangulSyllable

/**
 * 표준 발음법의 핵심 규칙으로 한글 표기를 소리 나는 대로 바꿉니다.
 *
 * 구현: 7종성, 연음, ㅎ 탈락/축약, 비음화, ㄹ 비음화, 유음화, 경음화, 구개음화.
 * 형태소 정보가 필요한 예외(사이시옷, ㄴ첨가, 한자어 ㄹ 뒤 경음화 등)는 다루지 않습니다.
 */
public object Pronunciation {
    private const val NONE = '\u0000'

    /** [tensification]이 false면 된소리되기를 적용하지 않습니다. (로마자 표기용) */
    public fun pronounce(text: String, tensification: Boolean = true): String {
        val src = HangulNormalizer.nfc(text)
        return buildString(src.length) {
            var i = 0
            while (i < src.length) {
                if (!src[i].isHangulSyllable()) {
                    append(src[i])
                    i++
                    continue
                }
                var j = i
                while (j < src.length && src[j].isHangulSyllable()) j++
                append(pronounceRun(src.substring(i, j), tensification))
                i = j
            }
        }
    }

    private fun pronounceRun(run: String, tensification: Boolean): String {
        val n = run.length
        val cho = CharArray(n)
        val jung = CharArray(n)
        val jong = CharArray(n)
        for (i in 0 until n) {
            val s = run[i].decompose() ?: error("음절이 아님: ${run[i]}")
            cho[i] = s.choseong
            jung[i] = s.jungseong
            jong[i] = s.jongseong ?: NONE
        }
        for (i in 0 until n - 1) boundary(i, cho, jung, jong, tensification)
        if (jong[n - 1] != NONE) jong[n - 1] = representative(jong[n - 1])
        return buildString(n) {
            for (i in 0 until n) {
                append(Hangul.compose(cho[i], jung[i], if (jong[i] == NONE) null else jong[i]) ?: run[i])
            }
        }
    }

    private fun boundary(i: Int, cho: CharArray, jung: CharArray, jong: CharArray, tensification: Boolean) {
        val a = jong[i]
        if (a == NONE) return
        val b = cho[i + 1]
        if (b == 'ㅇ') {
            liaison(i, cho, jung, jong)
            return
        }

        // ㅎ 탈락/축약
        if (a == 'ㅎ' || a == 'ㄶ' || a == 'ㅀ') {
            val keep = when (a) { 'ㄶ' -> 'ㄴ'; 'ㅀ' -> 'ㄹ'; else -> NONE }
            when (b) {
                'ㄱ', 'ㄷ', 'ㅈ' -> {
                    cho[i + 1] = when (b) { 'ㄱ' -> 'ㅋ'; 'ㄷ' -> 'ㅌ'; else -> 'ㅊ' }
                    jong[i] = keep
                    return
                }
                'ㅅ' -> {
                    cho[i + 1] = 'ㅆ'
                    jong[i] = keep
                    return
                }
                else -> jong[i] = if (keep != NONE) keep else 'ㄷ'
            }
        }

        // 자음 + ㅎ - 거센소리
        if (b == 'ㅎ') {
            val current = jong[i]
            val parts = CompoundJamo.split(current)
            val last = if (parts != null) parts[1] else current
            val aspirated = when (last) {
                'ㄱ', 'ㅋ', 'ㄲ' -> 'ㅋ'
                'ㄷ', 'ㅅ', 'ㅆ', 'ㅌ' -> 'ㅌ'
                'ㅂ', 'ㅍ' -> 'ㅍ'
                'ㅈ', 'ㅊ' -> 'ㅊ'
                else -> NONE
            }
            if (aspirated != NONE) {
                jong[i] = if (parts != null) parts[0] else NONE
                cho[i + 1] = aspirated
                return
            }
        }

        val orig = jong[i]
        var r = representative(orig)
        var next = b
        if (orig == 'ㄺ' && b == 'ㄱ') {
            r = 'ㄹ'
            if (tensification) next = 'ㄲ'
        } else if ((orig == 'ㄵ' || orig == 'ㄻ' || orig == 'ㄼ' || orig == 'ㄾ') && b in "ㄱㄷㅅㅈ") {
            if (tensification) next = tense(b)
        }
        when {
            r in "ㄱㄷㅂ" && next in "ㄴㅁ" -> r = nasal(r)
            next == 'ㄹ' && r in "ㅁㅇㄱㄷㅂ" -> {
                next = 'ㄴ'
                if (r in "ㄱㄷㅂ") r = nasal(r)
            }
            r == 'ㄴ' && next == 'ㄹ' -> r = 'ㄹ'
            r == 'ㄹ' && next == 'ㄴ' -> next = 'ㄹ'
            tensification && r in "ㄱㄷㅂ" && next in "ㄱㄷㅂㅅㅈ" -> next = tense(next)
        }
        jong[i] = r
        cho[i + 1] = next
    }

    /** 받침 + 모음(초성 ㅇ): 받침이 다음 글자 초성으로 넘어갑니다. */
    private fun liaison(i: Int, cho: CharArray, jung: CharArray, jong: CharArray) {
        when (val a = jong[i]) {
            'ㅇ' -> return
            'ㅎ' -> jong[i] = NONE
            'ㄶ', 'ㅀ' -> {
                cho[i + 1] = if (a == 'ㄶ') 'ㄴ' else 'ㄹ'
                jong[i] = NONE
            }
            else -> {
                val parts = CompoundJamo.split(a)
                if (parts != null) {
                    jong[i] = parts[0]
                    cho[i + 1] = if (parts[1] == 'ㅅ') 'ㅆ' else parts[1]
                } else {
                    cho[i + 1] = a
                    jong[i] = NONE
                }
            }
        }
        // 구개음화: ㄷ/ㅌ + 이
        if (jung[i + 1] == 'ㅣ') {
            if (cho[i + 1] == 'ㄷ') cho[i + 1] = 'ㅈ' else if (cho[i + 1] == 'ㅌ') cho[i + 1] = 'ㅊ'
        }
    }

    private fun representative(c: Char): Char = when (c) {
        'ㄱ', 'ㅋ', 'ㄲ', 'ㄳ', 'ㄺ' -> 'ㄱ'
        'ㄴ', 'ㄵ', 'ㄶ' -> 'ㄴ'
        'ㄷ', 'ㅅ', 'ㅆ', 'ㅈ', 'ㅊ', 'ㅌ', 'ㅎ' -> 'ㄷ'
        'ㄹ', 'ㄼ', 'ㄽ', 'ㄾ', 'ㅀ' -> 'ㄹ'
        'ㅁ', 'ㄻ' -> 'ㅁ'
        'ㅂ', 'ㅍ', 'ㅄ', 'ㄿ' -> 'ㅂ'
        else -> c // ㅇ
    }

    private fun nasal(c: Char): Char = when (c) { 'ㄱ' -> 'ㅇ'; 'ㄷ' -> 'ㄴ'; 'ㅂ' -> 'ㅁ'; else -> c }

    private fun tense(c: Char): Char = when (c) {
        'ㄱ' -> 'ㄲ'; 'ㄷ' -> 'ㄸ'; 'ㅂ' -> 'ㅃ'; 'ㅅ' -> 'ㅆ'; 'ㅈ' -> 'ㅉ'; else -> c
    }
}

/** 소리 나는 대로 바꿉니다. 예: `"국물".pronounce() == "궁물"` */
public fun String.pronounce(tensification: Boolean = true): String =
    Pronunciation.pronounce(this, tensification)

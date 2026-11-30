package io.github.mrjimin.hangul.romanize

import io.github.mrjimin.hangul.jamo.Hangul
import io.github.mrjimin.hangul.jamo.decompose
import io.github.mrjimin.hangul.phonetic.Pronunciation

/** 국어의 로마자 표기법(2000, 국립국어원)에 따른 로마자 변환. 소리 나는 대로 적되 된소리되기는 반영하지 않습니다. */
public object Romanizer {
    private val ONSET = arrayOf(
        "g", "kk", "n", "d", "tt", "r", "m", "b", "pp", "s",
        "ss", "", "j", "jj", "ch", "k", "t", "p", "h",
    )
    private val VOWEL = arrayOf(
        "a", "ae", "ya", "yae", "eo", "e", "yeo", "ye", "o", "wa",
        "wae", "oe", "yo", "u", "wo", "we", "wi", "yu", "eu", "ui", "i",
    )

    /** [capitalize]가 true면 각 단어의 첫 글자를 대문자로 씁니다. */
    public fun romanize(text: String, capitalize: Boolean = false): String {
        val pronounced = Pronunciation.pronounce(text, tensification = false)
        val out = StringBuilder(pronounced.length * 2)
        var prevFinal: Char? = null
        var startOfWord = true
        for (c in pronounced) {
            val s = c.decompose()
            val piece: String
            if (s == null) {
                piece = c.toString()
                prevFinal = null
            } else {
                val onset = if (s.choseong == 'ㄹ' && prevFinal == 'ㄹ') "l" else ONSET[Hangul.CHOSEONG.indexOf(s.choseong)]
                piece = onset + VOWEL[Hangul.JUNGSEONG.indexOf(s.jungseong)] + finalOf(s.jongseong)
                prevFinal = s.jongseong
            }
            if (capitalize && startOfWord && piece.isNotEmpty() && piece[0].isLetter()) {
                out.append(piece[0].uppercaseChar()).append(piece, 1, piece.length)
            } else {
                out.append(piece)
            }
            startOfWord = c == ' ' || c == '-'
        }
        return out.toString()
    }

    private fun finalOf(c: Char?): String = when (c) {
        null -> ""
        'ㄱ' -> "k"
        'ㄴ' -> "n"
        'ㄷ' -> "t"
        'ㄹ' -> "l"
        'ㅁ' -> "m"
        'ㅂ' -> "p"
        'ㅇ' -> "ng"
        else -> ""
    }
}

/** 로마자로 변환합니다. 예: `"한글".romanize() == "hangeul"` */
public fun String.romanize(capitalize: Boolean = false): String = Romanizer.romanize(this, capitalize)

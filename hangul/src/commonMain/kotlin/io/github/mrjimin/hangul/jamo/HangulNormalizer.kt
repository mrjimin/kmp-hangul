package io.github.mrjimin.hangul.jamo

/** 한글 정규화 조합형 자모(U+1100~), 호환 자모(U+3131~). */
public object HangulNormalizer {
    private const val L_BASE = 0x1100
    private const val V_BASE = 0x1161
    private const val T_BASE = 0x11A8
    private const val L_COUNT = 19
    private const val V_COUNT = 21
    private const val T_COUNT = 27

    public fun nfd(text: String): String = buildString(text.length * 2) {
        for (c in text) {
            val s = c.decompose()
            if (s == null) {
                append(c)
            } else {
                append((L_BASE + Hangul.CHOSEONG.indexOf(s.choseong)).toChar())
                append((V_BASE + Hangul.JUNGSEONG.indexOf(s.jungseong)).toChar())
                s.jongseong?.let { append((T_BASE + Hangul.JONGSEONG.indexOf(it)).toChar()) }
            }
        }
    }

    public fun nfc(text: String): String = buildString(text.length) {
        var i = 0
        while (i < text.length) {
            val l = text[i].code - L_BASE
            val v = if (i + 1 < text.length) text[i + 1].code - V_BASE else -1
            if (l in 0 until L_COUNT && v in 0 until V_COUNT) {
                val t = if (i + 2 < text.length) text[i + 2].code - T_BASE else -1
                val hasT = t in 0 until T_COUNT
                val syllable = Hangul.compose(
                    Hangul.CHOSEONG[l],
                    Hangul.JUNGSEONG[v],
                    if (hasT) Hangul.JONGSEONG[t] else null,
                )
                append(syllable ?: text[i])
                i += if (hasT) 3 else 2
            } else {
                append(text[i])
                i++
            }
        }
    }

    public fun toCompat(text: String): String = buildString(text.length) {
        for (c in text) {
            val code = c.code
            when {
                code - L_BASE in 0 until L_COUNT -> append(Hangul.CHOSEONG[code - L_BASE])
                code - V_BASE in 0 until V_COUNT -> append(Hangul.JUNGSEONG[code - V_BASE])
                code - T_BASE in 0 until T_COUNT -> append(Hangul.JONGSEONG[code - T_BASE])
                else -> append(c)
            }
        }
    }
}

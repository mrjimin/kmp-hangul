package io.github.mrjimin.hangul.jamo

public fun Char.isHangulSyllable(): Boolean = Hangul.isSyllable(this)

public fun Char.decompose(): Syllable? = Hangul.decompose(this)

public fun String.toJamo(): String = buildString(length * 3) {
    for (c in this@toJamo) {
        val s = c.decompose()
        if (s == null) {
            appendSplit(c)
        } else {
            append(s.choseong)
            appendSplit(s.jungseong)
            s.jongseong?.let { appendSplit(it) }
        }
    }
}

private fun StringBuilder.appendSplit(c: Char) {
    val parts = CompoundJamo.split(c)
    if (parts == null) append(c) else append(parts)
}

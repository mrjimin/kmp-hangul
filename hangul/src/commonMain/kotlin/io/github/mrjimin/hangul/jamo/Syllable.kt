package io.github.mrjimin.hangul.jamo

public data class Syllable(
    val choseong: Char,
    val jungseong: Char,
    val jongseong: Char?,
) {
    public fun toChar(): Char =
        Hangul.compose(choseong, jungseong, jongseong) ?: error("유효하지 않은 음절: $this")
}

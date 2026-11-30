package io.github.mrjimin.hangul.jamo

public object Hangul {
    internal const val SYLLABLE_FIRST: Int = 0xAC00
    internal const val SYLLABLE_LAST: Int = 0xD7A3

    private const val JUNGSEONG_COUNT = 21
    private const val JONGSEONG_COUNT = 28

    internal const val CHOSEONG: String = "ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ"
    internal const val JUNGSEONG: String = "ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ"
    internal const val JONGSEONG: String = "ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ"

    public fun isSyllable(char: Char): Boolean = char.code in SYLLABLE_FIRST..SYLLABLE_LAST
    public fun isChoseong(char: Char): Boolean = CHOSEONG.indexOf(char) >= 0
    public fun isJungseong(char: Char): Boolean = JUNGSEONG.indexOf(char) >= 0
    public fun isJongseong(char: Char): Boolean = JONGSEONG.indexOf(char) >= 0
    public fun isConsonant(char: Char): Boolean = char in 'ㄱ'..'ㅎ'
    public fun isVowel(char: Char): Boolean = char in 'ㅏ'..'ㅣ'

    public fun decompose(char: Char): Syllable? {
        if (!isSyllable(char)) return null
        val offset = char.code - SYLLABLE_FIRST
        val cho = offset / (JUNGSEONG_COUNT * JONGSEONG_COUNT)
        val jung = (offset % (JUNGSEONG_COUNT * JONGSEONG_COUNT)) / JONGSEONG_COUNT
        val jong = offset % JONGSEONG_COUNT
        return Syllable(CHOSEONG[cho], JUNGSEONG[jung], if (jong == 0) null else JONGSEONG[jong - 1])
    }

    public fun compose(choseong: Char, jungseong: Char, jongseong: Char? = null): Char? {
        val cho = CHOSEONG.indexOf(choseong)
        val jung = JUNGSEONG.indexOf(jungseong)
        if (cho < 0 || jung < 0) return null
        val jong = if (jongseong == null) 0 else JONGSEONG.indexOf(jongseong) + 1
        if (jongseong != null && jong == 0) return null
        return (SYLLABLE_FIRST + (cho * JUNGSEONG_COUNT + jung) * JONGSEONG_COUNT + jong).toChar()
    }
}

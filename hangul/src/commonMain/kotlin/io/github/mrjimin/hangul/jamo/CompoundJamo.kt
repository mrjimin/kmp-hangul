package io.github.mrjimin.hangul.jamo

internal object CompoundJamo {
    fun split(c: Char): String? = when (c) {
        'ㅘ' -> "ㅗㅏ"
        'ㅙ' -> "ㅗㅐ"
        'ㅚ' -> "ㅗㅣ"
        'ㅝ' -> "ㅜㅓ"
        'ㅞ' -> "ㅜㅔ"
        'ㅟ' -> "ㅜㅣ"
        'ㅢ' -> "ㅡㅣ"
        'ㄳ' -> "ㄱㅅ"
        'ㄵ' -> "ㄴㅈ"
        'ㄶ' -> "ㄴㅎ"
        'ㄺ' -> "ㄹㄱ"
        'ㄻ' -> "ㄹㅁ"
        'ㄼ' -> "ㄹㅂ"
        'ㄽ' -> "ㄹㅅ"
        'ㄾ' -> "ㄹㅌ"
        'ㄿ' -> "ㄹㅍ"
        'ㅀ' -> "ㄹㅎ"
        'ㅄ' -> "ㅂㅅ"
        else -> null
    }

    fun combineVowel(a: Char, b: Char): Char? = when (a) {
        'ㅗ' -> when (b) { 'ㅏ' -> 'ㅘ'; 'ㅐ' -> 'ㅙ'; 'ㅣ' -> 'ㅚ'; else -> null }
        'ㅜ' -> when (b) { 'ㅓ' -> 'ㅝ'; 'ㅔ' -> 'ㅞ'; 'ㅣ' -> 'ㅟ'; else -> null }
        'ㅡ' -> if (b == 'ㅣ') 'ㅢ' else null
        else -> null
    }

    fun combineFinal(a: Char, b: Char): Char? = when (a) {
        'ㄱ' -> if (b == 'ㅅ') 'ㄳ' else null
        'ㄴ' -> when (b) { 'ㅈ' -> 'ㄵ'; 'ㅎ' -> 'ㄶ'; else -> null }
        'ㄹ' -> when (b) {
            'ㄱ' -> 'ㄺ'; 'ㅁ' -> 'ㄻ'; 'ㅂ' -> 'ㄼ'; 'ㅅ' -> 'ㄽ'
            'ㅌ' -> 'ㄾ'; 'ㅍ' -> 'ㄿ'; 'ㅎ' -> 'ㅀ'; else -> null
        }
        'ㅂ' -> if (b == 'ㅅ') 'ㅄ' else null
        else -> null
    }
}

package io.github.mrjimin.hangul.keyboard

import io.github.mrjimin.hangul.composer.HangulComposer
import io.github.mrjimin.hangul.jamo.toJamo

/** 두벌식 자판 변환: 영타 - 한글. */
public object Dubeolsik {
    private const val KEYS = "qwertyuiopasdfghjklzxcvbnm"
    private const val JAMOS = "ㅂㅈㄷㄱㅅㅛㅕㅑㅐㅔㅁㄴㅇㄹㅎㅗㅓㅏㅣㅋㅌㅊㅍㅠㅜㅡ"
    private const val SHIFT_KEYS = "QWERTOP"
    private const val SHIFT_JAMOS = "ㅃㅉㄸㄲㅆㅒㅖ"

    /** 영문 키 하나에 대응하는 자모. 없으면 null. */
    public fun jamoOf(key: Char): Char? {
        val shift = SHIFT_KEYS.indexOf(key)
        if (shift >= 0) return SHIFT_JAMOS[shift]
        val i = KEYS.indexOf(key.lowercaseChar())
        return if (i >= 0) JAMOS[i] else null
    }

    /** 자모 하나를 입력하는 영문 키. 없으면 null. */
    public fun keyOf(jamo: Char): Char? {
        val shift = SHIFT_JAMOS.indexOf(jamo)
        if (shift >= 0) return SHIFT_KEYS[shift]
        val i = JAMOS.indexOf(jamo)
        return if (i >= 0) KEYS[i] else null
    }

    /** 영문 키 입력을 자모 열로 바꿉니다. 예: `"rk"` - `"ㄱㅏ"` */
    public fun toJamo(qwerty: String): String = buildString(qwerty.length) {
        for (c in qwerty) append(jamoOf(c) ?: c)
    }

    /** 영문 키 입력을 한글로 바꿉니다. 예: `"zhxmffls"` - `"코틀린"` */
    public fun toHangul(qwerty: String): String = HangulComposer().append(toJamo(qwerty)).toString()

    /** 한글을 그 글자를 입력하는 영문 키로 바꿉니다. 예: `"한글"` - `"gksrmf"` */
    public fun toQwerty(hangul: String): String = buildString(hangul.length * 3) {
        for (c in hangul.toJamo()) append(keyOf(c) ?: c)
    }
}

/** 영문 키 입력을 한글로 바꿉니다. */
public fun String.qwertyToHangul(): String = Dubeolsik.toHangul(this)

/** 한글을 영문 키 입력으로 바꿉니다. */
public fun String.hangulToQwerty(): String = Dubeolsik.toQwerty(this)

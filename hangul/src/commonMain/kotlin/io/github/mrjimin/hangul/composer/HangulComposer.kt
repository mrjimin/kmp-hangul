package io.github.mrjimin.hangul.composer

import io.github.mrjimin.hangul.jamo.CompoundJamo
import io.github.mrjimin.hangul.jamo.Hangul

public class HangulComposer {
    private val committed = StringBuilder()
    private var cho: Char? = null
    private var jung: Char? = null
    private var jong: Char? = null

    public val text: String get() = committed.toString() + composing()

    public val composingText: String get() = composing()

    public fun append(text: String): HangulComposer {
        for (c in text) append(c)
        return this
    }

    public fun append(c: Char): HangulComposer {
        when {
            Hangul.isVowel(c) -> inputVowel(c)
            Hangul.isConsonant(c) -> inputConsonant(c)
            else -> {
                commit()
                committed.append(c)
            }
        }
        return this
    }

    public fun commit() {
        committed.append(composing())
        cho = null
        jung = null
        jong = null
    }

    public fun backspace(): Boolean {
        val j = jong
        val v = jung
        when {
            j != null -> jong = CompoundJamo.split(j)?.get(0)
            v != null -> jung = CompoundJamo.split(v)?.get(0)
            cho != null -> cho = null
            committed.isNotEmpty() -> committed.deleteAt(committed.length - 1)
            else -> return false
        }
        return true
    }

    public fun clear() {
        committed.clear()
        cho = null
        jung = null
        jong = null
    }

    override fun toString(): String = text

    private fun composing(): String {
        val c = cho
        val v = jung
        return when {
            c != null && v != null -> (Hangul.compose(c, v, jong) ?: "$c$v${jong ?: ""}").toString()
            c != null -> c.toString()
            v != null -> v.toString()
            else -> ""
        }
    }

    private fun inputConsonant(c: Char) {
        if (!Hangul.isChoseong(c)) {
            // ㄳ
            if (cho != null && jung != null && jong == null && Hangul.isJongseong(c)) {
                jong = c
            } else {
                commit()
                committed.append(c)
            }
            return
        }
        if (cho == null && jung == null) {
            cho = c
            return
        }
        if (cho == null || jung == null) { // 자음만 있거나 모음만 있는 상태
            commit()
            cho = c
            return
        }
        val j = jong
        if (j == null) {
            if (Hangul.isJongseong(c)) jong = c else { commit(); cho = c }
        } else {
            val combined = CompoundJamo.combineFinal(j, c)
            if (combined != null) jong = combined else { commit(); cho = c }
        }
    }

    private fun inputVowel(v: Char) {
        val j = jong
        if (j != null) { // 연음
            val parts = CompoundJamo.split(j)
            val moved: Char
            if (parts != null) {
                jong = parts[0]
                moved = parts[1]
            } else {
                jong = null
                moved = j
            }
            commit()
            cho = moved
            jung = v
            return
        }
        val current = jung
        if (current == null) {
            jung = v
            return
        }
        val combined = CompoundJamo.combineVowel(current, v)
        if (combined != null) jung = combined else { commit(); jung = v }
    }
}

/** 자모 열을 음절로 조합합니다. `"ㅎㅏㄴㄱㅡㄹ".assembleJamo() == "한글"` */
public fun String.assembleJamo(): String = HangulComposer().append(this).toString()

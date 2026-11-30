package io.github.mrjimin.hangul.josa

import io.github.mrjimin.hangul.jamo.decompose
import io.github.mrjimin.hangul.jamo.isHangulSyllable

public fun String.hasBatchim(): Boolean = lastBatchim() != null

/** 마지막으로 읽히는 종성. 없으면 null. */
internal fun String.lastBatchim(): Char? {
    var i = length - 1
    while (i >= 0) {
        val c = this[i]
        when {
            c.isHangulSyllable() -> return c.decompose()?.jongseong
            c in '0'..'9' -> return digitBatchim(i)
            c in 'A'..'Z' || c in 'a'..'z' -> return latinBatchim(i)
        }
        i-- // 공백, 괄호, 문장부호 등은 건너뜀
    }
    return null
}

/** 숫자는 읽는 소리 기준, 끝의 0 개수로 십/백/천/만/억... 을 판단합니다. */
private fun String.digitBatchim(end: Int): Char? {
    var zeros = 0
    var found = false
    var i = end
    while (i >= 0) {
        val c = this[i]
        if (c == ',') { i--; continue }
        if (c !in '0'..'9') break
        if (c == '0') zeros++ else { found = true; break }
        i--
    }
    if (!found) return 'ㅇ' // 영
    if (zeros == 0) {
        return when (this[end]) {
            '1', '7', '8' -> 'ㄹ' // 일 칠 팔
            '3' -> 'ㅁ'           // 삼
            '6' -> 'ㄱ'           // 육
            else -> null
        }
    }
    val group = zeros / 4
    return if (group == 0) {
        when (zeros) { 1 -> 'ㅂ'; 2 -> 'ㄱ'; else -> 'ㄴ' } // 십 백 천
    } else {
        when (group) { 1 -> 'ㄴ'; 2 -> 'ㄱ'; 4 -> 'ㅇ'; else -> null } // 만 억 (조) 경
    }
}

private fun String.latinBatchim(end: Int): Char? {
    val last = this[end]
    if (last in 'A'..'Z' && end > 0 && this[end - 1] in 'A'..'Z') {
        return when (last) {
            'L', 'R' -> 'ㄹ'
            'M' -> 'ㅁ'
            'N' -> 'ㄴ'
            else -> null
        }
    }
    val l = last.lowercaseChar()
    if (l == 'g' && end > 0 && this[end - 1].lowercaseChar() == 'n') return 'ㅇ'
    return when (l) {
        'l' -> 'ㄹ'
        'm' -> 'ㅁ'
        'n' -> 'ㄴ'
        else -> null
    }
}

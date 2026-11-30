package io.github.mrjimin.hangul.search

import io.github.mrjimin.hangul.jamo.Hangul
import io.github.mrjimin.hangul.jamo.decompose

/** 한글 음절을 초성으로 바꿉니다. 음절이 아닌 문자는 그대로 둡니다. */
public fun String.choseong(): String = buildString(length) {
    for (c in this@choseong) append(c.decompose()?.choseong ?: c)
}

/** 초성 검색: 이 문자열 안에 [query]와 일치하는 부분이 있으면 true. */
public fun String.containsChoseong(query: String): Boolean {
    if (query.isEmpty()) return true
    if (query.length > length) return false
    for (start in 0..length - query.length) {
        if (matchesAt(start, query)) return true
    }
    return false
}

/** 초성 검색: 이 문자열이 [query]로 시작하면 true. */
public fun String.startsWithChoseong(query: String): Boolean =
    query.length <= length && matchesAt(0, query)

private fun String.matchesAt(start: Int, query: String): Boolean {
    for (i in query.indices) {
        val target = this[start + i]
        val q = query[i]
        val ok = if (Hangul.isChoseong(q)) target == q || target.decompose()?.choseong == q else target == q
        if (!ok) return false
    }
    return true
}

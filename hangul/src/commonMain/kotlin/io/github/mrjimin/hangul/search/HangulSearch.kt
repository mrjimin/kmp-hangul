package io.github.mrjimin.hangul.search

import io.github.mrjimin.hangul.jamo.CompoundJamo
import io.github.mrjimin.hangul.jamo.Hangul
import io.github.mrjimin.hangul.jamo.HangulNormalizer
import io.github.mrjimin.hangul.jamo.decompose
import io.github.mrjimin.hangul.keyboard.Dubeolsik

/**
 * 한글 검색: 초성, 미완성 글자(하 - 한), 영타(gksrmf - 한글)를 한 번에 처리합니다.
 */
public object HangulSearch {
    public fun contains(text: String, query: String, ignoreCase: Boolean = true): Boolean =
        search(text, query, ignoreCase, anywhere = true)

    public fun startsWith(text: String, query: String, ignoreCase: Boolean = true): Boolean =
        search(text, query, ignoreCase, anywhere = false)

    private fun search(text: String, query: String, ignoreCase: Boolean, anywhere: Boolean): Boolean {
        if (query.isEmpty()) return true
        val t = prepare(text, ignoreCase)
        if (find(t, prepare(query, ignoreCase), anywhere)) return true
        if (query.all { it in 'a'..'z' || it in 'A'..'Z' }) {
            val typed = Dubeolsik.toHangul(query)
            if (typed != query && find(t, prepare(typed, ignoreCase), anywhere)) return true
        }
        return false
    }

    private fun prepare(s: String, ignoreCase: Boolean): String {
        val n = HangulNormalizer.nfc(s)
        return if (ignoreCase) n.lowercase() else n
    }

    private fun find(text: String, query: String, anywhere: Boolean): Boolean {
        if (query.length > text.length) return false
        val lastStart = if (anywhere) text.length - query.length else 0
        for (start in 0..lastStart) {
            if (matchesAt(text, start, query)) return true
        }
        return false
    }

    private fun matchesAt(text: String, start: Int, query: String): Boolean {
        for (i in query.indices) {
            if (!charMatches(text[start + i], query[i], i == query.length - 1)) return false
        }
        return true
    }

    private fun charMatches(target: Char, q: Char, isLast: Boolean): Boolean {
        if (target == q) return true
        val t = target.decompose()
        if (Hangul.isChoseong(q)) return t?.choseong == q
        if (!isLast || t == null) return false
        val qs = q.decompose() ?: return false
        if (qs.choseong != t.choseong) return false
        if (qs.jungseong == t.jungseong) {
            val qj = qs.jongseong ?: return true // 하 - 한
            val tj = t.jongseong ?: return false
            return qj == tj || CompoundJamo.split(tj)?.get(0) == qj // 갈 - 갋
        }
        // 오 - 와 (겹모음의 앞부분만 입력된 상태)
        return qs.jongseong == null && CompoundJamo.split(t.jungseong)?.get(0) == qs.jungseong
    }
}

/** 초성/미완성 글자/영타를 지원하는 포함 검색. */
public fun String.smartContains(query: String, ignoreCase: Boolean = true): Boolean =
    HangulSearch.contains(this, query, ignoreCase)

/** 초성/미완성 글자/영타를 지원하는 접두 검색. */
public fun String.smartStartsWith(query: String, ignoreCase: Boolean = true): Boolean =
    HangulSearch.startsWith(this, query, ignoreCase)

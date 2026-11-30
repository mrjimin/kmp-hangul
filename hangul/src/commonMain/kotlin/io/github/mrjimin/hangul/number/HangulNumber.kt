package io.github.mrjimin.hangul.number

/** 숫자 - 한글 읽기. Long 범위(경 단위까지)를 지원합니다. */
public object HangulNumber {
    private const val DIGITS = "영일이삼사오육칠팔구"
    private const val SMALL_UNITS = "십백천"
    private val SMALL_VALUES = longArrayOf(10, 100, 1000)
    private const val BIG_UNITS = "만억조경"
    private val BIG_VALUES = longArrayOf(10_000L, 100_000_000L, 1_000_000_000_000L, 10_000_000_000_000_000L)
    private val BIG_NAMES = arrayOf("", "만", "억", "조", "경")
    private val SMALL_NAMES = arrayOf("", "십", "백", "천")

    /** 숫자를 한글로 읽습니다. 예: `12500` - `"일만이천오백"` */
    public fun toHangul(number: Long, spaced: Boolean = false): String {
        if (number == 0L) return "영"
        val digits = number.toString().removePrefix("-")
        val groupCount = (digits.length + 3) / 4
        val out = StringBuilder()
        if (number < 0) out.append("마이너스 ")
        var first = true
        for (g in groupCount - 1 downTo 0) {
            val end = digits.length - g * 4
            val start = maxOf(0, end - 4)
            val segment = readSegment(digits.substring(start, end))
            if (segment.isEmpty()) continue
            if (spaced && !first) out.append(' ')
            out.append(segment).append(BIG_NAMES[g])
            first = false
        }
        return out.toString()
    }

    private fun readSegment(seg: String): String = buildString {
        for (i in seg.indices) {
            val d = seg[i] - '0'
            if (d == 0) continue
            val unit = seg.length - 1 - i
            if (!(d == 1 && unit > 0)) append(DIGITS[d])
            append(SMALL_NAMES[unit])
        }
    }

    /** 한글로 쓴 수를 숫자로 바꿉니다. 해석할 수 없거나 Long 범위를 넘으면 null. */
    public fun parse(text: String): Long? {
        var s = text.filterNot { it == ' ' || it == ',' }
        var negative = false
        if (s.startsWith("마이너스")) {
            negative = true
            s = s.substring("마이너스".length)
        }
        if (s.isEmpty()) return null
        var total = 0L
        var section = 0L
        var digit = -1L
        var touched = false
        for (c in s) {
            val d = if (c == '공') 0 else DIGITS.indexOf(c)
            val small = SMALL_UNITS.indexOf(c)
            val big = BIG_UNITS.indexOf(c)
            when {
                d >= 0 -> {
                    if (digit != -1L) return null
                    digit = d.toLong()
                    touched = true
                }
                small >= 0 -> {
                    section += (if (digit == -1L) 1L else digit) * SMALL_VALUES[small]
                    digit = -1L
                    touched = true
                }
                big >= 0 -> {
                    if (digit != -1L) section += digit
                    if (!touched) section = 1L
                    val unit = BIG_VALUES[big]
                    if (section > Long.MAX_VALUE / unit) return null
                    val add = section * unit
                    if (total > Long.MAX_VALUE - add) return null
                    total += add
                    section = 0L
                    digit = -1L
                    touched = false
                }
                else -> return null
            }
        }
        if (digit != -1L) section += digit
        if (total > Long.MAX_VALUE - section) return null
        total += section
        return if (negative) -total else total
    }
}

public fun Long.toHangul(spaced: Boolean = false): String = HangulNumber.toHangul(this, spaced)

public fun Int.toHangul(spaced: Boolean = false): String = HangulNumber.toHangul(this.toLong(), spaced)

/** 한글로 쓴 수를 Long으로 바꿉니다. 해석할 수 없으면 null. */
public fun String.parseHangulNumber(): Long? = HangulNumber.parse(this)

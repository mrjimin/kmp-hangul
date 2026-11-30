package io.github.mrjimin.hangul.josa

/** 받침 유무에 따라 형태가 바뀌는 조사. */
public enum class Josa(public val withBatchim: String, public val withoutBatchim: String) {
    EUN_NEUN("은", "는"),
    I_GA("이", "가"),
    EUL_REUL("을", "를"),
    GWA_WA("과", "와"),
    EURO_RO("으로", "로"),
    IRANG_RANG("이랑", "랑"),
    A_YA("아", "야"),
    IRA_RA("이라", "라"),
    IEYO_YEYO("이에요", "예요");

    /** [text] 뒤에 올 조사 형태를 고릅니다. */
    public fun pick(text: String): String = choose(withBatchim, withoutBatchim, text.lastBatchim())
}

private fun choose(withBatchim: String, withoutBatchim: String, batchim: Char?): String = when {
    batchim == null -> withoutBatchim
    batchim == 'ㄹ' && withBatchim == "으로" -> withoutBatchim // ㄹ 받침 예외
    else -> withBatchim
}

/** 뒤에 올 조사만 반환합니다. 예: `"사과".josa(Josa.EUL_REUL) == "를"` */
public fun String.josa(josa: Josa): String = josa.pick(this)

/** 알맞은 조사를 붙여 반환합니다. 예: `"사과".withJosa(Josa.EUL_REUL) == "사과를"` */
public fun String.withJosa(josa: Josa): String = this + josa.pick(this)

/**
 * `"받침 있을 때/없을 때"` 형태의 직접 지정 조사를 고릅니다. `"(으)로"`도 허용합니다.
 * 예: `"책".josa("은/는") == "은"`
 */
public fun String.josa(particle: String): String {
    val normalized = if (particle == "(으)로") "으로/로" else particle
    val slash = normalized.indexOf('/')
    require(slash > 0 && slash < normalized.length - 1) {
        "조사는 \"은/는\" 형태로 지정하세요: $particle"
    }
    return choose(normalized.substring(0, slash), normalized.substring(slash + 1), lastBatchim())
}

public fun String.withJosa(particle: String): String = this + josa(particle)

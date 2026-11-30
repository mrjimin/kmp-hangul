import io.github.mrjimin.hangul.composer.HangulComposer
import io.github.mrjimin.hangul.jamo.toJamo
import io.github.mrjimin.hangul.josa.Josa
import io.github.mrjimin.hangul.josa.withJosa
import io.github.mrjimin.hangul.keyboard.hangulToQwerty
import io.github.mrjimin.hangul.keyboard.qwertyToHangul
import io.github.mrjimin.hangul.number.parseHangulNumber
import io.github.mrjimin.hangul.number.toHangul
import io.github.mrjimin.hangul.phonetic.pronounce
import io.github.mrjimin.hangul.romanize.romanize
import io.github.mrjimin.hangul.search.choseong
import io.github.mrjimin.hangul.search.smartContains

fun main() {
    println("닭".toJamo()) // ㄷㅏㄹㄱ
    println("한글".choseong()) // ㅎㄱ

    val fruits = listOf("사과", "바나나", "딸기", "코틀린")
    println(fruits.filter { it.smartContains("ㅂㄴㄴ") }) // [바나나]
    println(fruits.filter { it.smartContains("zhxm") }) // [코틀린]
    println(fruits.filter { it.smartContains("딸") }) // [딸기]

    println("사과".withJosa(Josa.EUL_REUL)) // 사과를
    println("서울".withJosa(Josa.EURO_RO)) // 서울로
    println("Kotlin".withJosa(Josa.EUN_NEUN)) // Kotlin은
    println("10".withJosa(Josa.EUL_REUL)) // 10을

    println("zhxmffls".qwertyToHangul()) // 코틀린
    println("한글".hangulToQwerty()) // gksrmf

    println(12500.toHangul())  // 일만이천오백
    println("이억오천만".parseHangulNumber()) // 250000000

    println("국물".pronounce()) // 궁물
    println("신라".romanize()) // silla
    println("서울 한강".romanize(capitalize = true)) // Seoul Hangang

    val composer = HangulComposer()
    for (jamo in "ㅎㅏㄴㄱㅡㄹ") {
        composer.append(jamo)
        println("$jamo - ${composer.text}")
    }
}
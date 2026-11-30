package io.github.mrjimin.hangul.romanize

import kotlin.test.Test
import kotlin.test.assertEquals

class RomanizerTest {
    @Test
    fun `기본 자음과 모음을 로마자로 바꾼다`() {
        assertEquals("hangeul", "한글".romanize())
        assertEquals("seoul", "서울".romanize())
        assertEquals("busan", "부산".romanize())
        assertEquals("daegu", "대구".romanize())
        assertEquals("incheon", "인천".romanize())
        assertEquals("gwangju", "광주".romanize())
        assertEquals("jeju", "제주".romanize())
        assertEquals("gyeongju", "경주".romanize())
        assertEquals("ulsan", "울산".romanize())
        assertEquals("hangang", "한강".romanize())
    }

    @Test
    fun `겹모음을 로마자로 바꾼다`() {
        assertEquals("wae", "왜".romanize())
        assertEquals("won", "원".romanize())
        assertEquals("ye", "예".romanize())
        assertEquals("ui", "의".romanize())
        assertEquals("hui", "희".romanize())
        assertEquals("uijeongbu", "의정부".romanize())
    }

    @Test
    fun `쌍자음은 그대로 반영한다`() {
        assertEquals("kkachi", "까치".romanize())
        assertEquals("ppalli", "빨리".romanize())
    }

    @Test
    fun `받침은 대표음으로 적는다`() {
        assertEquals("ot", "옷".romanize())
        assertEquals("bak", "밖".romanize())
        assertEquals("gap", "값".romanize())
        assertEquals("dak", "닭".romanize())
    }

    @Test
    fun `비음화는 소리 나는 대로 적는다`() {
        assertEquals("gungmul", "국물".romanize())
        assertEquals("baengma", "백마".romanize())
        assertEquals("jongno", "종로".romanize())
        assertEquals("dongnip", "독립".romanize())
        assertEquals("dongnimmun", "독립문".romanize())
    }

    @Test
    fun `유음화는 ll로 적는다`() {
        assertEquals("silla", "신라".romanize())
        assertEquals("kallal", "칼날".romanize())
        assertEquals("seollal", "설날".romanize())
    }

    @Test
    fun `연음과 구개음화는 소리 나는 대로 적는다`() {
        assertEquals("gachi", "같이".romanize())
        assertEquals("haedoji", "해돋이".romanize())
        assertEquals("seoraksan", "설악산".romanize())
        assertEquals("joa", "좋아".romanize())
        assertEquals("mani", "많이".romanize())
    }

    @Test
    fun `ㅎ 축약은 소리 나는 대로 적는다`() {
        assertEquals("joko", "좋고".romanize())
        assertEquals("nota", "놓다".romanize())
    }

    @Test
    fun `된소리되기는 반영하지 않는다`() {
        assertEquals("hakgyo", "학교".romanize())
        assertEquals("dokdo", "독도".romanize())
        assertEquals("apgujeong", "압구정".romanize())
        assertEquals("nakdonggang", "낙동강".romanize())
        assertEquals("baekdusan", "백두산".romanize())
    }

    @Test
    fun `ㄹ은 모음 앞에서 r 자음 앞이나 끝에서 l이다`() {
        assertEquals("guri", "구리".romanize())
        assertEquals("seoul", "서울".romanize())
        assertEquals("ulsan", "울산".romanize())
    }

    @Test
    fun `대한민국처럼 이어지는 낱말을 그대로 적는다`() {
        assertEquals("daehanminguk", "대한민국".romanize())
        assertEquals("haeundae", "해운대".romanize())
    }

    @Test
    fun `한글이 아닌 문자는 그대로 둔다`() {
        assertEquals("Hello seoul 123!", "Hello 서울 123!".romanize())
    }

    @Test
    fun `각 단어의 첫 글자를 대문자로 쓸 수 있다`() {
        assertEquals("Seoul Hangang", "서울 한강".romanize(capitalize = true))
        assertEquals("Hangeul", "한글".romanize(capitalize = true))
    }

    @Test
    fun `객체로도 같은 결과를 얻는다`() {
        assertEquals("hangeul", Romanizer.romanize("한글"))
    }
}

package ch07.javalang;

// ============================================================
// [실습예제 7-4] Character 클래스
// 포인트 : compareTo()는 두 문자의 코드 차이를 돌려줘요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   c c
//   c
//   31
//   99
//
//   A
//   p
//   LATIN SMALL LETTER A
//   CIRCUMFLEX ACCENT
//   true
//   false
// ============================================================
public class WrapperCharacter {
    public static void main(String[] args) {
        Character ch = new Character('c');
        System.out.print(ch + " ");
        System.out.println(ch.charValue());
        System.out.println(ch.toString());
        System.out.println(ch.compareTo('D'));
        System.out.println(ch.hashCode());
        System.out.println();
        System.out.println(Character.toUpperCase('a'));
        System.out.println(Character.toLowerCase('P'));
        System.out.println(Character.getName('a'));
        System.out.println(Character.getName('^'));
        System.out.println(Character.isDigit('5'));
        System.out.println(Character.isDigit('$'));
    }
}

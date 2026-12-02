package ch07.javalang;

// ============================================================
// [실습예제 7-2] Integer 래퍼 클래스
// 포인트 : new Integer()는 제거 예정(경고). 요즘은 Integer.valueOf()나 오토박싱
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   나이: 20
//   학번: 20121105
//   false
//   24567
//   255
//   11111111
//   ff
// ============================================================
public class WrapperInteger {
    public static void main(String[] args) {
        Integer age = new Integer(20);
        Integer snum = new Integer("20121105");
        System.out.println("나이: " + age);
        System.out.println("학번: " + snum.intValue());
        System.out.println(age.equals(snum));
        System.out.println(Integer.parseInt("24567"));
        System.out.println(Integer.parseInt("ff", 16));
        System.out.println(Integer.toBinaryString(255));
        System.out.println(Integer.toString(255, 16));
    }
}

package ch02.programming.basic;

// ============================================================
// [실습예제 2-1] 자바의 클래스 구조
// 포인트 : main()이 write()를 호출하면서 필드 값을 인자로 넘겨요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   자바의 프로그램 구조
//   필드
//   메소드
// ============================================================
public class HelloProgramming {
    // 필드: 하나의 클래스에 여러 개
    static String fd = "필드";
    static String md = "메소드";
    // 메소드: 하나의 클래스에 여러 개

    public static void main(String[] args) {
        System.out.println("자바의 프로그램 구조");
        write(fd);
        write(md);
    }

    public static void write(String word) {
        System.out.println(word);
    }
}

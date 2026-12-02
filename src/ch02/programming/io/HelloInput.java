package ch02.programming.io;

// ============================================================
// [실습예제 2-7] Scanner로 다양한 자료형 입력
// 포인트 : next()는 문자열, nextInt()는 정수. 자료형이 안 맞으면 예외 발생
// 입력 예 : 홍길동 2013
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   이름과 학번을 입력하세요.
//   홍길동 2013
//   이름: 홍길동, 학번: 2013
// ============================================================
public class HelloInput {
    public static void main(String[] args) {
        java.util.Scanner input =
                new java.util.Scanner(System.in);
        System.out.println("이름과 학번을 입력하세요.");
        String name = input.next();
        int num = input.nextInt();
        System.out.println("이름: " + name +
                ", 학번: " + num);
    }
}

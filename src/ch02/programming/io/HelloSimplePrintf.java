package ch02.programming.io;

// ============================================================
// [실습예제 2-9] printf()의 형식 지정자
// 포인트 : %d 정수, %f 실수(기본 6자리), %s 문자열, %c 문자, %n 줄바꿈
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   나이: 27, 몸무게: 70, 키: 175.800000, 혈액형: O
// ============================================================
public class HelloSimplePrintf {
    public static void main(String[] args) {
        byte age = 27;
        int weight = 70;
        double height = 175.8;
        System.out.printf(
                "나이: %d, 몸무게: %d, 키: %f, ",
                age, weight, height);
        System.out.printf("%s: %c %n", "혈액형", 'O');
    }
}

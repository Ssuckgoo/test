package ch02.practice;

// 문제.
// 변수와 출력
// 이름(String), 나이(int), 키(double)를 변수에 저장하고 printf로 "이름: 홍길동, 나이: 20, 키: 175.5"처럼 출력하세요. 키는 소수 첫째 자리까지 출력합니다.
public class Q1 {
    public static void main(String[] args) {
        String name = "홍길동";
        int age = 20;
        double height = 175.5;
        System.out.printf("이름: %s, 나이: %d, 키: %.1f%n", name, age, height);
    }
}

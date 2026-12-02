package ch02.practice;

// 문제.
// 진법 출력
// 정수 255를 printf를 사용해서 10진수, 8진수, 16진수(대문자)로 한 줄에 출력하세요.
public class Q2 {
    public static void main(String[] args) {
        int n = 255;
        System.out.printf("%d %o %X%n", n, n, n);
    }
}

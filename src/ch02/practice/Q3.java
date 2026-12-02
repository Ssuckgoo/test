package ch02.practice;

import java.util.Scanner;

// 문제.
// 합과 평균
// 정수 두 개를 입력받아 합과 평균을 출력하세요. 평균은 소수 둘째 자리까지 출력합니다.
// 입력 예 : 7 8
public class Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        // 2가 아니라 2.0으로 나눠야 소수점이 나와요
        System.out.printf("합: %d, 평균: %.2f%n", a + b, (a + b) / 2.0);
    }
}

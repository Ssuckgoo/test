package ch03.practice;

import java.util.Scanner;

// 문제.
// 짝수 홀수
// 정수를 하나 입력받아 짝수인지 홀수인지 출력하세요. 조건 연산자(? :)를 사용합니다.
public class Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        System.out.println(n % 2 == 0 ? "짝수" : "홀수");
    }
}

package ch08.practice;

import java.util.Scanner;

// 문제.
// 안전한 나눗셈
// 정수 두 개를 입력받아 나눈 몫을 출력하세요. 0으로 나누면 "0으로 나눌 수 없어요"를 출력하고, 어떤 경우든 마지막에 "종료"를 출력합니다.
// 입력 예 : 10 0
public class Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        try {
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("0으로 나눌 수 없어요");
        } finally {
            System.out.println("종료");
        }
    }
}

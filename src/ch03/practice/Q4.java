package ch03.practice;

import java.util.Scanner;

// 심화.
// 윤년 판별
// 연도를 입력받아 윤년인지 출력하세요.
// 4의 배수이면서 100의 배수가 아니거나, 400의 배수이면 윤년입니다.
public class Q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int year = input.nextInt();
        boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        System.out.println(leap ? "윤년" : "평년");
    }
}

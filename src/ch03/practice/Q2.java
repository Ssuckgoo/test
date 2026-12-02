package ch03.practice;

import java.util.Scanner;

// 문제.
// 초를 시분초로
// 초(정수)를 입력받아 "1시간 1분 5초"처럼 출력하세요.
// 입력 예 : 3665
public class Q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sec = input.nextInt();
        System.out.printf("%d시간 %d분 %d초%n", sec / 3600, sec % 3600 / 60, sec % 60);
    }
}

package ch03.practice;

import java.util.Scanner;

// 문제.
// 계절 출력
// 월(1~12)을 입력받아 switch로 계절을 출력하세요. 범위를 벗어나면 "잘못된 월"을 출력합니다.
// 봄 3~5, 여름 6~8, 가을 9~11, 겨울 12~2
public class Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int month = input.nextInt();
        switch (month) {
            case 3: case 4: case 5:
                System.out.println("봄"); break;
            case 6: case 7: case 8:
                System.out.println("여름"); break;
            case 9: case 10: case 11:
                System.out.println("가을"); break;
            case 12: case 1: case 2:
                System.out.println("겨울"); break;
            default:
                System.out.println("잘못된 월");
        }
    }
}

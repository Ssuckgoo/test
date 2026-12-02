package ch04.practice;

// 문제.
// 짝수의 합
// 1부터 100까지 짝수의 합을 출력하세요.
public class Q1 {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 2; i <= 100; i += 2) {
            sum += i;
        }
        System.out.println(sum);
    }
}

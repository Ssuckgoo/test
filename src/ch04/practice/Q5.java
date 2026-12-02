package ch04.practice;

// 심화.
// 소수 출력
// 2부터 50까지의 소수를 한 줄에 출력하세요. break를 사용합니다.
public class Q5 {
    public static void main(String[] args) {
        for (int n = 2; n <= 50; n++) {
            boolean prime = true;
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) System.out.print(n + " ");
        }
        System.out.println();
    }
}

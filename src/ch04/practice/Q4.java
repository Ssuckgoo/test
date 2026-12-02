package ch04.practice;

// 문제.
// 래기드 배열의 행별 합
// { {1, 2}, {3, 4, 5}, {6} }의 행별 합을 출력하세요.
public class Q4 {
    public static void main(String[] args) {
        int[][] data = { {1, 2}, {3, 4, 5}, {6} };
        for (int i = 0; i < data.length; i++) {
            int sum = 0;
            for (int v : data[i]) {
                sum += v;
            }
            System.out.printf("%d행의 합: %d%n", i, sum);
        }
    }
}

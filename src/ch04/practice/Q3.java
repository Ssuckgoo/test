package ch04.practice;

// 문제.
// 최댓값과 최솟값
// 배열 { 34, 7, 89, 12, 56 }에서 최댓값과 최솟값을 찾아 출력하세요.
public class Q3 {
    public static void main(String[] args) {
        int[] data = { 34, 7, 89, 12, 56 };
        int max = data[0], min = data[0];
        for (int v : data) {
            if (v > max) max = v;
            if (v < min) min = v;
        }
        System.out.printf("최댓값: %d, 최솟값: %d%n", max, min);
    }
}

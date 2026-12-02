package ch02.practice;

// 심화.
// 영수증
// 상품명, 단가, 수량을 3건 변수로 만들고, 이름은 왼쪽 정렬, 숫자는 오른쪽 정렬로 줄을 맞춰 출력한 뒤 합계를 출력하세요.
public class Q4 {
    public static void main(String[] args) {
        System.out.printf("%-10s%8d%4d%n", "Pen", 1500, 3);
        System.out.printf("%-10s%8d%4d%n", "Note", 2000, 2);
        System.out.printf("%-10s%8d%4d%n", "Bag", 35000, 1);
        int total = 1500 * 3 + 2000 * 2 + 35000 * 1;
        System.out.printf("합계: %,d원%n", total);
    }
}

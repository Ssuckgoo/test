package ch04.array.basic;

// ============================================================
// [실습예제 4-11] System.arraycopy()와 for-each
// 포인트 : arraycopy(원본, 원본시작, 대상, 대상시작, 개수)
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   1 2 3 4 5 6 7
//   10 5 6 7 50 60 70 80
// ============================================================
public class Arraycopy {
    public static void main(String[] args) {
        int[] copyFrom = { 1, 2, 3, 4, 5, 6, 7 };
        int[] copyTo = { 10, 20, 30, 40, 50, 60, 70, 80 };
        System.arraycopy(copyFrom, 4, copyTo, 1, 3);
        for (int value : copyFrom)
            System.out.print(value + " ");
        System.out.println();
        for (int value : copyTo)
            System.out.print(value + " ");
    }
}

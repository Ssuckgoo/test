package ch04.array.basic;

// ============================================================
// [실습예제 4-12] 이차원 배열 원소 참조
// 포인트 : 행의 수는 mtrx.length, 열의 수는 mtrx[i].length
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   3 5 0
//   7 2 8
// ============================================================
public class MultiDimArray {
    public static void main(String[] args) {
        int mtrx[][] = new int[2][3];
        mtrx[0][0] = 3; mtrx[0][1] = 5; mtrx[0][2] = 0;
        mtrx[1][0] = 7; mtrx[1][1] = 2; mtrx[1][2] = 8;
        for (int i = 0; i < mtrx.length; i++) {
            for (int j = 0; j < mtrx[i].length; j++)
                System.out.print(mtrx[i][j] + " ");
            System.out.println();
        }
    }
}

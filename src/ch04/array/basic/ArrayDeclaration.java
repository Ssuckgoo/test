package ch04.array.basic;

// ============================================================
// [실습예제 4-7] 배열 선언·생성과 length
// 포인트 : 배열 변수에 새 배열을 다시 대입할 수 있어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   4
//   3
//   6
//   7
// ============================================================
public class ArrayDeclaration {
    public static void main(String[] args) {
        int[] month;
        double[] values;
        month = new int[4];
        values = new double[3];
        System.out.println(month.length);
        System.out.println(values.length);
        char[] ch = new char[6];
        float[] data = new float[5];
        data = new float[7];
        System.out.println(ch.length);
        System.out.println(data.length);
    }
}

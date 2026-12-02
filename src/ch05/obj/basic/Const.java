package ch05.obj.basic;

// ============================================================
// [실습예제 5-12] 지역변수 final
// 포인트 : final 변수는 다시 대입할 수 없어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   배열 크기: 5
//   배열 크기: 5
// ============================================================
public class Const {
    public static void main(String[] args) {
        final int maxSize = 5;
        // maxSize = 6; // 컴파일 오류: 다시 대입 불가
        int data[] = new int[maxSize];
        System.out.println("배열 크기: " + data.length);
        System.out.println("배열 크기: " + maxSize);
    }
}

package ch08.exception;

// ============================================================
// [실습예제 8-5] 체크 예외를 처리하지 않은 경우
// 포인트 : 원래 컴파일되지 않는 예제라 해당 줄을 주석 처리했어요. 주석을 풀면 오류가 나요
// ============================================================
public class CheckedException {
    public static void main(String[] args) {
        // 컴파일 오류: ClassNotFoundException을 처리하지 않음
        // System.out.println(Class.forName("java.lang.Object"));
    }
}

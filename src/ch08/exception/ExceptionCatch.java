package ch08.exception;

// ============================================================
// [실습예제 8-4] 여러 catch 블록
// 포인트 : 구체적인(하위) 예외부터 적어야 해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   e.getMessage(): For input string: "1123.45"
//   java.lang.NumberFormatException: For input string: "1123.45"
//       at java.base/java.lang.NumberFormatException.forInputString(NumberFormatException.java:67)
//       at java.base/java.lang.Integer.parseInt(Integer.java:662)
//       at java.base/java.lang.Integer.parseInt(Integer.java:778)
//       at ch08.exception.ExceptionCatch.main(ExceptionCatch.java:줄번호)
//   data = 0
// ============================================================
public class ExceptionCatch {
    public static void main(String[] args) {
        int data = 0;
        try {
            data = Integer.parseInt("1123.45");
        } catch (ClassCastException e) {
            System.out.println("예외 메시지 : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("e.getMessage(): " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("data = " + data);
    }
}

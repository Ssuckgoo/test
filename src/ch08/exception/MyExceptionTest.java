package ch08.exception;

// ============================================================
// [실습예제 8-9] 사용자 정의 예외
// 포인트 : Exception을 상속하고 throw로 직접 발생시켜요
// 참고 : 패키지 안에 있으므로 예외 이름 앞에 패키지명이 붙어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   e: ch08.exception.MyException: 내가 만든 예외
//   e.getMessage(): 내가 만든 예외
// ============================================================
class MyException extends Exception {
    public MyException(String msg) {
        super(msg);
    }
}

public class MyExceptionTest {
    public static void main(String[] args) {
        try {
            doException(true);
        } catch (MyException e) {
            System.out.println("e: " + e);
            System.out.println("e.getMessage(): " + e.getMessage());
        }
    }

    public static void doException(boolean bool) throws MyException {
        if (bool)
            throw new MyException("내가 만든 예외");
    }
}

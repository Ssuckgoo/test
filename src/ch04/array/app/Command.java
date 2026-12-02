package ch04.array.app;

// ============================================================
// [실습예제 4-16] 명령행 인자 출력
// 포인트 : args는 문자열 배열. 숫자로 쓰려면 Integer.parseInt()
// 실행 인자 : 45 78 89 Java
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   명령행 인자 개수 = 4
//   45 78 89 Java
// ============================================================
public class Command {
    public static void main(String[] args) {
        System.out.println("명령행 인자 개수 = " + args.length);
        for (String value : args)
            System.out.print(value + " ");
    }
}

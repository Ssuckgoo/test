package ch07.javautil;

// ============================================================
// [실습예제 7-8] StringTokenizer 활용
// 포인트 : 구분자를 바꾸면 나뉘는 결과가 달라져요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   토큰 수: 6
//   public.static.void.main(String[].args).{.
//   토큰 수: 3
//   public static void main.String[] args. {.
//   토큰 수: 4
//   public static void main.String. args. .
//   토큰 수: 9
//   public static void main.(.String.[.]. args.). .{.
//   public static void main(String[] args) {
// ============================================================
import java.util.StringTokenizer;

public class StringTokenizerTest {
    public static void main(String[] args) {
        String str = "public static void main(String[] args) {";
        printToken(new StringTokenizer(str));
        printToken(new StringTokenizer(str, "()"));
        printToken(new StringTokenizer(str, "()[]{}"));
        printToken(new StringTokenizer(str, "()[]{},", true));
        printToken(new StringTokenizer(str), " ");
    }

    public static void printToken(StringTokenizer st) {
        System.out.println("토큰 수: " + st.countTokens());
        while (st.hasMoreTokens())
            System.out.print(st.nextToken() + ".");
        System.out.println();
    }

    public static void printToken(StringTokenizer st, String delim) {
        while (st.hasMoreTokens())
            System.out.print(st.nextToken(delim) + " ");
        System.out.println();
    }
}

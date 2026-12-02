package ch07.enumeration;

// ============================================================
// [실습예제 7-18] 열거형과 switch/values()
// 포인트 : values()로 모든 상수를 배열로 얻어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   c
//   csharp C# 언어
//   c cpp java csharp
// ============================================================
public class EnumTest {
    public enum PL { c, cpp, java, csharp }

    public static void main(String[] args) {
        PL clang = PL.c;
        System.out.println(clang);
        clang = PL.csharp;
        switch (clang) {
            case csharp:
                System.out.println(clang + " C# 언어");
                break;
            default:
                break;
        }
        for (PL p1 : PL.values())
            System.out.print(p1 + " ");
        System.out.println();
    }
}

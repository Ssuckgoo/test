package ch07.javalang;

// ============================================================
// [실습예제 7-1] Object와 Math
// 포인트 : hashCode와 toString의 값은 실행마다 달라질 수 있어요
// 참고 : hashCode와 @ 뒤의 값은 실행할 때마다 달라질 수 있어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   class java.lang.Object
//   523429237
//   java.lang.Object@1f32e575
//   3.141592653589793
//   -3
//   4
//   81.0
//   9.0
// ============================================================
public class ObjectMath {
    public static void main(String[] args) {
        Object obj = new Object();
        System.out.println(obj.getClass());
        System.out.println(obj.hashCode());
        System.out.println(obj.toString());
        System.out.println(Math.PI);
        System.out.println(Math.round(-3.5));
        System.out.println(Math.abs(-4));
        System.out.println(Math.pow(3, 4));
        System.out.println(Math.sqrt(81));
    }
}

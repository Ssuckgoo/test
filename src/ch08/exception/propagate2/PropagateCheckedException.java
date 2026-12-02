package ch08.exception.propagate2;

// ============================================================
// [실습예제 8-8] main()까지 전달된 체크 예외
// 포인트 : 없는 클래스라 실제로 예외가 나요(의도된 예외)
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   Exception in thread "main" java.lang.ClassNotFoundException: java.lang.ObjectX
//       at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
//       at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
//       at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:526)
//       at java.base/java.lang.Class.forName0(Native Method)
//       at java.base/java.lang.Class.forName(Class.java:423)
//       at java.base/java.lang.Class.forName(Class.java:414)
//       at ch08.exception.propagate2.PropagateCheckedException.main(PropagateCheckedException.java:줄번호)
// ============================================================
public class PropagateCheckedException {
    public static void main(String[] args) throws ClassNotFoundException {
        System.out.println(Class.forName("java.lang.ObjectX"));
    }
}

package ch02.programming.basic;

// ============================================================
// [실습예제 2-6] 필드와 지역변수의 초기 값
// 포인트 : 필드는 기본값이 자동 저장되지만 지역변수는 직접 초기화해야 해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   100
//   0
//   false
//   null
// ============================================================
public class HelloDefaultValue {
    // 필드 선언
    static int def;
    static boolean bool;
    static String name;

    public static void main(String[] args) {
        // 지역 변수는 사용 전에 초기화
        int n = 100;
        System.out.println(n);
        // 필드는 기본 값이 자동 저장됨
        System.out.println(def);
        System.out.println(bool);
        System.out.println(name);
    }
}

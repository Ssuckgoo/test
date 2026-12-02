package ch03.operator;

// ============================================================
// [실습예제 3-11] 연산자 우선순위
// 포인트 : 산술, 관계, 논리 순으로 계산. 헷갈리면 괄호를 써요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   false
//   false
//   true
//   true
//   true
// ============================================================
public class PriorityOP {
    public static void main(String[] args) {
        System.out.println((3 + 4 > 2) && (2 > 5));
        System.out.println(3 + 4 > 2 && 2 > 5);
        System.out.println((3 + 4 * 3) == 15);
        System.out.println(3 + 4 * 3 == 15);
        System.out.println(180 / 18 > 3 && 2 < 5);
    }
}

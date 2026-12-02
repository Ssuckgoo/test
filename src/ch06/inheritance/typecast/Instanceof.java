package ch06.inheritance.typecast;

// ============================================================
// [실습예제 6-16] instanceof로 안전한 형 변환
// 포인트 : 다운 캐스팅 전에 instanceof로 확인해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   she는 Staff 객체가 아니다.
//   p는 Staff 객체이다.
// ============================================================
public class Instanceof {
    public static void main(String[] args) {
        Person she = new Person("이소라", 2056432);
        if (she instanceof Staff) {
            Staff s1 = (Staff) she;
        } else {
            System.out.println("she는 Staff 객체가 아니다.");
        }
        Person p = new Staff("정희규", 1187543, "경희대학교", 3456, "교직원");
        if (p instanceof Staff) {
            Staff s2 = (Staff) p;
            System.out.println("p는 Staff 객체이다.");
        }
    }
}

package ch06.inheritance.typecast;

// ============================================================
// [실습예제 6-15] 참조형의 다운 캐스팅
// 포인트 : 실제 객체가 그 하위 타입일 때만 안전해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   이소라 2056432
//   정희규 1187543
//   경희대학교 3456
//   교직원
// ============================================================
public class DownCasting {
    public static void main(String[] args) {
        Person she = new Person("이소라", 2056432);
        System.out.println(she.name + " " + she.number);
        // Faculty f = she; // 컴파일 오류
        // Faculty f1 = (Faculty) she; // 실행 시 ClassCastException
        Person p = new Staff("정희규", 1187543, "경희대학교", 3456, "");
        Staff s = (Staff) p; // 실제 객체가 Staff라 안전
        s.division = "교직원";
        System.out.println(p.name + " " + p.number);
        System.out.println(s.univ + " " + s.idNumber);
        System.out.println(s.division);
    }
}

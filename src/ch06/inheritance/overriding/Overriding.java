package ch06.inheritance.overriding;

// ============================================================
// [실습예제 6-21] 오버라이딩과 동적 바인딩
// 포인트 : 변수 타입과 관계없이 실제 객체의 메소드가 실행돼요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   이름 : 이소라, 주민번호 : 2056432
//   이름 : 강명희, 주민번호 : 1145782, 대학 : 한양대학교, 직원번호 : 38764
//   이름 : 정희규, 주민번호 : 1167429, 대학 : 보드대학교, 직원번호 : 1287, 부서 : 기획처
//   이름 : 정희규, 주민번호 : 1167429, 대학 : 보드대학교, 직원번호 : 1287, 부서 : 기획처
//   이름 : 정희규, 주민번호 : 1167429, 대학 : 보드대학교, 직원번호 : 1287, 부서 : 기획처
// ============================================================
public class Overriding {
    public static void main(String[] args) {
        Person she = new Person("이소라", 2056432);
        she.printInfo();
        Person f = new Faculty("강명희", 1145782, "한양대학교", 38764);
        f.printInfo(); // Faculty.printInfo()
        Person he = new Staff("정희규", 1167429, "보드대학교", 1287, "기획처");
        he.printInfo(); // Staff.printInfo()
        Faculty fac = (Faculty) he;
        fac.printInfo(); // 여전히 Staff.printInfo()
        Staff s = (Staff) he;
        s.printInfo(); // Staff.printInfo()
    }
}

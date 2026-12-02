package ch06.inheritance.overriding;

// ============================================================
// [실습예제 6-20] Staff의 재정의와 super 호출
// 포인트 : super.printInfo()로 상위의 구현을 호출해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   이름 : 이소라, 주민번호 : 2056432
//   이름 : 강명희, 주민번호 : 1145782, 대학 : 한양대학교, 직원번호 : 38764
//   이름 : 정희규, 주민번호 : 1167429, 대학 : 보드대학교, 직원번호 : 1287, 부서 : 기획처
//   이름 : 정희규, 주민번호 : 1167429, 대학 : 보드대학교, 직원번호 : 1287
// ============================================================
public class Staff extends Faculty {
    public String division;

    public Staff(String name, long number, String univ, long idNumber, String division) {
        super(name, number, univ, idNumber);
        this.division = division;
    }

    @Override
    public void printInfo() {
        System.out.print("이름 : " + super.name + ", 주민번호 : " + super.getSNumber());
        System.out.print(", 대학 : " + univ + ", 직원번호 : " + super.idNumber);
        System.out.println(", 부서 : " + division);
    }

    public void printFacultyInfo() {
        super.printInfo();
    }

    public static void main(String[] args) {
        Person person = new Person("이소라", 2056432);
        person.printInfo();
        Faculty f = new Faculty("강명희", 1145782, "한양대학교", 38764);
        f.printInfo();
        Staff he = new Staff("정희규", 1167429, "보드대학교", 1287, "기획처");
        he.printInfo();
        he.printFacultyInfo();
    }
}

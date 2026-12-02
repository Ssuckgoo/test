package ch06.inheritance.typecast;

// ============================================================
// [실습예제 6-14] 참조형의 업 캐스팅
// 포인트 : 하위에서 상위로는 자동 변환. 객체 자체는 바뀌지 않아요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   이소라 2056432
//   강명희 1145782
//   한양대학교 38764
//   정희규 1187345
//   경희대학교 3456
//   교직원
// ============================================================
public class UpCasting {
    public static void main(String[] args) {
        Person she = new Person("이소라", 2056432);
        System.out.println(she.name + " " + she.number);
        Faculty f = new Faculty("강명희", 1145782, "한양대학교", 38764);
        Person p = f; // 업 캐스팅
        System.out.println(p.name + " " + p.number);
        System.out.println(f.univ + " " + f.idNumber);
        Staff s = new Staff("정희규", 1187345, "경희대학교", 3456, "교직원");
        f = s; // Staff → Faculty
        System.out.println(f.name + " " + f.number);
        System.out.println(f.univ + " " + f.idNumber);
        System.out.println(s.division);
    }
}

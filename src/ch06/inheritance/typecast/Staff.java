package ch06.inheritance.typecast;

// ============================================================
// [실습예제 6-13] Faculty를 상속한 Staff
// 포인트 : Person - Faculty - Staff로 이어지는 다단계 상속
// ============================================================
public class Staff extends Faculty {
    public String division;
    public Staff(String name, long number,
            String univ, long idNumber, String division) {
        super(name, number, univ, idNumber);
        this.division = division;
    }
}

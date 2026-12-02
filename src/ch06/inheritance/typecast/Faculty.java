package ch06.inheritance.typecast;

// ============================================================
// [실습예제 6-12] Person을 상속한 Faculty
// 포인트 : super.number로 상위 필드를 참조해요
// ============================================================
public class Faculty extends Person {
    public String univ;
    public long idNumber;
    public Faculty(String name, long number,
            String univ, long idNumber) {
        super(name, number);
        this.univ = univ;
        this.idNumber = idNumber;
    }

    public long getSNumber() {
        return super.number;
    }
}

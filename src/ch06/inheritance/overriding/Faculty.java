package ch06.inheritance.overriding;

// ============================================================
// [실습예제 6-19] Faculty의 printInfo() 오버라이딩
// 포인트 : @Override를 붙이면 컴파일러가 실수를 잡아줘요
// ============================================================
public class Faculty extends Person {
    public String univ;
    public long idNumber;

    public Faculty(String name, long number, String univ, long idNumber) {
        super(name, number);
        this.univ = univ;
        this.idNumber = idNumber;
    }

    public long getSNumber() {
        return super.number;
    }

    @Override
    public void printInfo() {
        System.out.print("이름 : " + super.name + ", 주민번호 : " + super.number);
        System.out.println(", 대학 : " + univ + ", 직원번호 : " + idNumber);
    }
}

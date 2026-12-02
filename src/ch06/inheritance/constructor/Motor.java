package ch06.inheritance.constructor;

// ============================================================
// [실습예제 6-5] super(...)로 상위 생성자 호출
// 포인트 : 상위 부분이 먼저 초기화돼요. super(...)는 첫 문장
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   차량 : 자동차
//   최대속도 : 300.0 km
//   좌석 : 4 명
//   배기량 : 5000 cc
// ============================================================
public class Motor extends Vehicle {
    public String name = "자동차";
    public int displacement;

    public Motor() {
        super();
    }

    public Motor(double maxSpeed, int seater, int displacement) {
        super(maxSpeed, seater);
        this.displacement = displacement;
    }

    public void printInfo() {
        System.out.println(super.name + " : " + this.name);
        System.out.println("최대속도 : " + maxSpeed + " km");
        System.out.println("좌석 : " + seater + " 명");
        System.out.println("배기량 : " + displacement + " cc");
    }

    public static void main(String[] args) {
        Motor myCar = new Motor(300, 4, 5000);
        myCar.printInfo();
    }
}

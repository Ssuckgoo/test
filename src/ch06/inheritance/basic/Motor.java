package ch06.inheritance.basic;

// ============================================================
// [실습예제 6-3] this와 super로 필드 구분
// 포인트 : super.name은 Vehicle의 name, this.name은 Motor의 name
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   차량 : 자동차
//   최대속도 : 300.0 km
//   좌석 : 2 명
//   배기량 : 3500 cc
// ============================================================
public class Motor extends Vehicle {
    public String name = "자동차";
    public int displacement;

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public void setSeater(int seater) {
        this.seater = seater;
    }

    public void setDisplacement(int displacement) {
        this.displacement = displacement;
    }

    public void printInfo() {
        System.out.println(super.name + " : " + this.name);
        System.out.println("최대속도 : " + maxSpeed + " km");
        System.out.println("좌석 : " + seater + " 명");
        System.out.println("배기량 : " + displacement + " cc");
    }

    public static void main(String[] args) {
        Motor myCar = new Motor();
        myCar.setMaxSpeed(300);
        myCar.setSeater(2);
        myCar.setDisplacement(3500);
        myCar.printInfo();
    }
}

package ch06.inheritance.constructor;

// ============================================================
// [실습예제 6-4] 생성자를 구현한 Vehicle
// 포인트 : 기본 생성자와 인자 생성자를 모두 제공해요
// ============================================================
public class Vehicle {
    public String name = "차량";
    public double maxSpeed;
    public int seater;

    public Vehicle() {
    }

    public Vehicle(double maxSpeed, int seater) {
        this.maxSpeed = maxSpeed;
        this.seater = seater;
    }
}

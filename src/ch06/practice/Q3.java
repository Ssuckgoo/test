package ch06.practice;

// 문제.
// 추상 클래스
// 추상 클래스 Employee(이름, 추상 메소드 pay())를 만들고, FullTime은 월급을, PartTime은 시급 x 시간을 돌려주게 구현하세요.
public class Q3 {
    static abstract class Employee {
        String name;

        Employee(String name) { this.name = name; }

        abstract int pay();
    }

    static class FullTime extends Employee {
        int salary;

        FullTime(String name, int salary) {
            super(name);
            this.salary = salary;
        }

        @Override
        int pay() { return salary; }
    }

    static class PartTime extends Employee {
        int wage, hours;

        PartTime(String name, int wage, int hours) {
            super(name);
            this.wage = wage;
            this.hours = hours;
        }

        @Override
        int pay() { return wage * hours; }
    }

    public static void main(String[] args) {
        Employee[] list = { new FullTime("김철수", 3000000), new PartTime("이영희", 12000, 80) };
        for (Employee e : list) {
            System.out.println(e.name + " : " + e.pay() + "원");
        }
    }
}

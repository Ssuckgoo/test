package ch06.practice;

// 문제.
// 동물 소리
// Animal 클래스의 sound()를 Dog는 "멍멍", Cat은 "야옹"으로 오버라이딩하고, Animal 배열에 담아 반복문으로 호출하세요.
public class Q1 {
    static class Animal {
        void sound() { System.out.println("..."); }
    }

    static class Dog extends Animal {
        @Override
        void sound() { System.out.println("멍멍"); }
    }

    static class Cat extends Animal {
        @Override
        void sound() { System.out.println("야옹"); }
    }

    public static void main(String[] args) {
        Animal[] list = { new Dog(), new Cat() };
        for (Animal a : list) {
            a.sound();
        }
    }
}

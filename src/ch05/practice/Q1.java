package ch05.practice;

// 문제.
// Book 클래스
// 제목(title)과 가격(price) 필드, 두 값을 받는 생성자, 정보를 출력하는 print()를 가진 Book 클래스를 만들고 객체 2개를 출력하세요.
public class Q1 {
    static class Book {
        String title;
        int price;

        Book(String title, int price) {
            this.title = title;
            this.price = price;
        }

        void print() {
            System.out.println(title + " : " + price + "원");
        }
    }

    public static void main(String[] args) {
        new Book("절대 자바", 30000).print();
        new Book("자바 연습", 15000).print();
    }
}

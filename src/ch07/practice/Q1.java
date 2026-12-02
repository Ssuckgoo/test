package ch07.practice;

// 문제.
// 문자열 다루기
// 문자열 "Hello Java"의 길이, 모두 대문자로 바꾼 것, "Java"의 시작 위치, 앞 5글자를 출력하세요.
public class Q1 {
    public static void main(String[] args) {
        String s = "Hello Java";
        System.out.println(s.length());
        System.out.println(s.toUpperCase());
        System.out.println(s.indexOf("Java"));
        System.out.println(s.substring(0, 5));
    }
}

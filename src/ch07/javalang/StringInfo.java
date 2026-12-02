package ch07.javalang;

// ============================================================
// [실습예제 7-5] String 메소드 활용
// 포인트 : String은 불변. replace()는 원본을 바꾸지 않고 새 문자열을 줘요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   0 2
//   박철수 김철수
//   컴퓨터 5
//   1 4
//   java language
//   Java
//   JAVA
//   false
//   true
//   ava
// ============================================================
public class StringInfo {
    public static void main(String[] args) {
        String num = "20123458";
        String name = new String("김철수");
        String dept = new String(new char[] {'컴','퓨','터','공','학'});
        String java = new String("java");
        System.out.printf("%d %d%n", num.compareTo("20123458"), num.compareTo("20123456"));
        System.out.printf("%s %s%n", name.replace("김", "박"), name);
        System.out.printf("%s %d%n", dept.substring(0, 3), dept.length());
        System.out.printf("%d %d%n", java.indexOf('a'), java.length());
        System.out.println(java.concat(" language"));
        System.out.println(java.replace('j', 'J'));
        System.out.println(java.toUpperCase());
        System.out.println(java.equals("JAVA"));
        System.out.println(java.equalsIgnoreCase("JAVA"));
        System.out.println(java.substring(1));
    }
}

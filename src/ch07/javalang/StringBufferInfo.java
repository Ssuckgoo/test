package ch07.javalang;

// ============================================================
// [실습예제 7-6] StringBuffer로 문자열 수정
// 포인트 : StringBuffer는 가변이라 같은 객체 안에서 내용이 바뀌어요
// 참고 : 슬라이드에는 "java programming language"이지만 실제 결과는 띄어쓰기가 달라요
// 참고 : 슬라이드처럼 나오게 하려면 insert(4, " programming")으로 바꾸면 돼요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   20
//   java language
//   java  programminglanguage
//   42
//   java  programminglanguage
//   Objective-C  programminglanguage
//   Objective
//   Objective-C  programminglanguage
//   Objective-D  programminglanguage
// ============================================================
public class StringBufferInfo {
    public static void main(String[] args) {
        StringBuffer pg = new StringBuffer("java");
        System.out.println(pg.capacity());
        System.out.println(pg.append(" language"));
        System.out.println(pg.insert(5, " programming"));
        System.out.println(pg.capacity());
        System.out.println(pg);
        System.out.println(pg.replace(0, 4, "Objective-C"));
        System.out.println(pg.substring(0, 9));
        System.out.println(pg);
        pg.setCharAt(10, 'D');
        System.out.println(pg);
    }
}

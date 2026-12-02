package ch05.practice;

// 문제.
// setter 검증
// private int score를 가진 Student 클래스를 만드세요. setScore는 0~100이 아니면 "잘못된 점수"를 출력하고 값을 바꾸지 않습니다. 90과 150을 차례로 넣고 결과를 확인하세요.
public class Q2 {
    static class Student {
        private int score;

        int getScore() { return score; }

        void setScore(int score) {
            if (score < 0 || score > 100) {
                System.out.println("잘못된 점수");
                return;
            }
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.setScore(90);
        s.setScore(150);
        System.out.println(s.getScore());
    }
}

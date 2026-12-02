package ch08.practice;

// 문제.
// Runnable 스레드
// 이름을 받아 1부터 3까지 "이름 : 숫자"를 0.1초 간격으로 출력하는 Runnable을 만들고 스레드 2개로 실행하세요. 두 스레드가 끝나면 main에서 "모두 종료"를 출력합니다. (힌트 : join())
public class Q3 {
    static class Task implements Runnable {
        private String name;

        Task(String name) { this.name = name; }

        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println(name + " : " + i);
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Thread t1 = new Thread(new Task("A"));
        Thread t2 = new Thread(new Task("B"));
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("모두 종료");
    }
}

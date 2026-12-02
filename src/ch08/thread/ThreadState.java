package ch08.thread;

// ============================================================
// [실습예제 8-13] 스레드 상태와 우선순위
// 포인트 : interrupt()를 받으면 sleep 중에 InterruptedException이 발생해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   스레드의 상태 종류 : 6가지
//   NEW RUNNABLE BLOCKED WAITING TIMED_WAITING TERMINATED
//   기본 우선순위: 5
//   1. 상태: NEW
//   2. 상태: TIMED_WAITING
//   변경 우선순위: 7
//   InterruptedException이 발생하여 스레드를 종료합니다.
//   3. 상태: TERMINATED
// ============================================================
public class ThreadState implements Runnable {
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                Thread.sleep(40);
                System.out.println(Thread.currentThread().getState() + " : " + i);
            }
        } catch (InterruptedException e) {
            System.out.println("InterruptedException이 발생하여 스레드를 종료합니다.");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("스레드의 상태 종류 : " + Thread.State.values().length + "가지");
        for (Thread.State s : Thread.State.values()) System.out.print(s + " ");
        System.out.println();
        Thread th = new Thread(new ThreadState());
        System.out.println("기본 우선순위: " + th.getPriority());
        System.out.println("1. 상태: " + th.getState());
        th.start();
        Thread.sleep(10);
        System.out.println("2. 상태: " + th.getState());
        th.setPriority(Thread.NORM_PRIORITY + 2);
        System.out.println("변경 우선순위: " + th.getPriority());
        th.interrupt();
        th.join();
        System.out.println("3. 상태: " + th.getState());
    }
}

package ch08.thread;

// ============================================================
// [실습예제 8-12] Runnable 구현
// 포인트 : 작업(Runnable)과 실행 스레드(Thread)를 분리해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   main 스레드: main
//   현재 스레드 수: 2
//   Thread-0 sum(1:5) = 15
// ============================================================
class SumThread implements Runnable {
    private int end;

    public SumThread(int end) { this.end = end; }

    public void run() {
        int sum = 0;
        for (int i = 1; i <= end; i++) sum += i;
        System.out.println("현재 스레드 수: " + Thread.activeCount());
        System.out.println(Thread.currentThread().getName()
                + " sum(1:" + end + ") = " + sum);
    }

    public static void main(String[] args) {
        System.out.println("main 스레드: " + Thread.currentThread().getName());
        Runnable r = new SumThread(5);
        Thread th = new Thread(r);
        th.start();
    }
}

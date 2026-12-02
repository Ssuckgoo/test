package ch08.thread;

// ============================================================
// [실습예제 8-10] Thread 상속
// 포인트 : run()을 재정의하고 start()로 시작해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   Thread-0 : 1
//   Thread-0 : 2
//   Thread-0 : 3
//   Thread-0 : 4
//   Thread-0 : 5
//   Thread-0 : 6
//   Thread-0 : 7
//   Thread-0 : 8
//   Thread-0 : 9
//   Thread-0 : 10
// ============================================================
class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++)
            System.out.println(getName() + " : " + i);
    }
}

public class SimpleThread {
    public static void main(String[] args) {
        MyThread th = new MyThread();
        th.start();
    }
}

package ch08.thread;

// ============================================================
// [실습예제 8-11] 두 개의 스레드를 동시에 실행
// 포인트 : 출력 순서와 활성 스레드 수는 실행할 때마다 달라져요
// 참고 : 결과는 실행할 때마다 달라져요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   증가 스레드 : 1, 활성화된 스레드 수: 3
//   감소 스레드 : 5, 활성화된 스레드 수: 3
//   증가 스레드 : 2, 활성화된 스레드 수: 3
//   감소 스레드 : 4, 활성화된 스레드 수: 3
//   감소 스레드 : 3, 활성화된 스레드 수: 3
//   증가 스레드 : 3, 활성화된 스레드 수: 3
//   증가 스레드 : 4, 활성화된 스레드 수: 3
//   감소 스레드 : 2, 활성화된 스레드 수: 3
//   증가 스레드 : 5, 활성화된 스레드 수: 3
//   감소 스레드 : 1, 활성화된 스레드 수: 3
// ============================================================
class IncThread extends Thread {
    public IncThread(String name) { setName(name); }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            try { Thread.sleep(500); } catch (InterruptedException e) { }
            System.out.println(getName() + " : " + i
                    + ", 활성화된 스레드 수: " + activeCount());
        }
    }
}

class DecThread extends Thread {
    public DecThread(String name) { setName(name); }

    public void run() {
        for (int i = 5; i >= 1; i--) {
            try { Thread.sleep(500); } catch (InterruptedException e) { }
            System.out.println(getName() + " : " + i
                    + ", 활성화된 스레드 수: " + activeCount());
        }
    }
}

public class ThreadTest {
    public static void main(String[] args) {
        new IncThread("증가 스레드").start();
        new DecThread("감소 스레드").start();
    }
}

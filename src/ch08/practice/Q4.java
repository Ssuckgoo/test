package ch08.practice;

// 심화.
// 동기화 카운터
// 스레드 2개가 같은 카운터를 10만 번씩 증가시킵니다. synchronized를 붙였을 때 항상 200000이 되는지, 떼면 어떻게 되는지 비교해 보세요.
public class Q4 {
    static class Counter {
        int value = 0;

        // synchronized를 지우고 여러 번 실행해 보세요
        synchronized void increase() { value++; }
    }

    static class Worker extends Thread {
        Counter c;

        Worker(Counter c) { this.c = c; }

        @Override
        public void run() {
            for (int i = 0; i < 100000; i++) {
                c.increase();
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Counter c = new Counter();
        Worker w1 = new Worker(c);
        Worker w2 = new Worker(c);
        w1.start();
        w2.start();
        w1.join();
        w2.join();
        System.out.println(c.value);
    }
}

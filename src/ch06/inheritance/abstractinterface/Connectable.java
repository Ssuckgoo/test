package ch06.inheritance.abstractinterface;

// ============================================================
// [실습예제 6-28] 인터페이스 Connectable
// 포인트 : 필드는 자동으로 상수, 메소드는 자동으로 public abstract
// ============================================================
public interface Connectable {
    public static final String name = "연결 방법: USB";
    public abstract void connect();
}

package ex0811;

public interface InterfaceB {
    void methodA();
    void methodB();
}

class Test {
    public static void main(String[] args) {
        A a = new A(); // 다 가능
        InterfaceA ia = new A(); // 다 가능
        InterfaceB ib = new A(); // A랑 B만 가능
    }
}
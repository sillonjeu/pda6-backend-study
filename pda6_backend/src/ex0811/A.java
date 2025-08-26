package ex0811;

interface InterfaceA extends InterfaceB {
    void methodC();
    void methodD();
}
public class A implements InterfaceA {
    public void methodA() {}
    public void methodB() {}
    public void methodC() {}
    public void methodD() {}
}

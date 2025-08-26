interface SmartPhone {
    void turnOn();
    void turnOff();
}

public class SamsungPhone implements SmartPhone {
    public void turnOn() {
        System.out.println("***Samsong***");
    }
    public void turnOff() {
        System.out.println("띠로리로");
    }
}

class ApplePhone implements SmartPhone {
    public void turnOn() {
        System.out.println("@@@Hello@@@");
    }

    @Override
    public void turnOff() {
        System.out.println("띠로리로");
    }
}
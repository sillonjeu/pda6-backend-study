public class Jaedragon {
    SmartPhone myPhone;

    public Jaedragon() {}

    public void buyPhone(SmartPhone smartPhone) {
        myPhone = smartPhone;
    }

    public void turnOnPhone() {
        myPhone.turnOn();
    }

    public void turnOffPhone() {
        myPhone.turnOff();
    }
}

class Cook {
    SmartPhone myPhone;

    public Cook() {}

    public void buyPhone(SmartPhone smartPhone) {
        myPhone = smartPhone;
    }

    public void turnOnPhone() {
        myPhone.turnOn();
    }

    public void turnOffPhone() {
        myPhone.turnOff();
    }
 }
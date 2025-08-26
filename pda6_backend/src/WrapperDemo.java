import java.util.ArrayList;
import java.util.List;

public class WrapperDemo {

    public static void main(String[] args) {

//        Human<Bottle> junho = new Human<>();
//        junho.openBottle(new WaterBottle());
//        junho.openBottle(new JuiceBottle());
        // junho.openBottle(new Cup());

        List list = new ArrayList();
        list.add("A");
        list.add(3);
        String str1 = (String) list.get(1);
        String str2 = (String) list.get(2);



    }
}

class Human<T extends Bottle> {
    void openBottle(T container) {
        container.open();
    }

    void pour() {

    }
}

class Bottle {
    void open() {
        System.out.println("뚜껑이 열림");
    }
}

class WaterBottle extends Bottle {}
class JuiceBottle extends Bottle {}
class Cup {}

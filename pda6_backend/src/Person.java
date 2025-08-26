public class Person {

    String name = "pius";
    private int age;
    private String gender;

    Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    Person(int age, String gender) {
        this.age = age;
        this.gender = gender;
    }

    public String getName() { return name; }
    // 세터의 역할은 ..? 값을 세팅하는 것 말고, 이상한 값을 넣지 않도록 걸러주는 역할도 한다.
    public void setAge(int age) {
        this.age = age;
    }
}

class PersonDemo {
    public static void main(String[] args) {
        Person sillonjeu = new Person("sillonjeu", 26, "male");
        System.out.println(sillonjeu.getName());
    }
}

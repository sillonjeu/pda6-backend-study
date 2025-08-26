package bank;

public class Member {
    private String id;
    private String name;
    private int birth;
    private String user_id;
    private String pw;

    Member(String id, String name, int birth) {
        this.id = id;
        this.name = name;
        this.birth = birth;
    }

    Member(String name, int birth) {
        this.name = name;
        this.birth = birth;
    }

//    public String getName() {}
//    public int getBirth() {}

}

class Main {
    public static void main(String[] args) {
        // 회원가입 요청을 해야 함

    }
}

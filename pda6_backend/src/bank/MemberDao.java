package bank;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class MemberDao {
    // DB 연결 -> map으로 대체

    // 왜 int가 아니라 Integer를 넣었나..? -> 어떤 타입도 다 들어갈 수 있어.
    // 근데 여기에 .. 타입이 들어가야하는데, 그러면 int는 타입이 아니냐?
    // 참조형 타입만 들어갈 수 있다. 정확히는 class만 들어갈 수 있다!!
    private Map<Integer, Member> map = new HashMap<>();
    private int count = 0;

    public void getMember(String name, int birth) {
        Member member = new Member(name, birth);
        map.put(count, member);
        count += 1;
    }

}

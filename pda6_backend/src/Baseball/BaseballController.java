package Baseball;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class BaseballController {

    static Random random = new Random();
    static Set<Integer> uniqueNumbers = new HashSet<>();
    BaseballView baseballView = new BaseballView();
    BaseballModel baseballModel = new BaseballModel(generateUniqueRandomNumbers(4, 10));

    public void run() {

    }

    public static int[] generateUniqueRandomNumbers(int count, int max) {
        int[] result = new int[count];
        int index = 0;

        while (uniqueNumbers.size() < count) {
            int randomNumber = random.nextInt(max); // 0부터 max-1까지의 랜덤 정수
            if (uniqueNumbers.add(randomNumber)) {
                result[index++] = randomNumber;
            }
        }
        return result;
    }

//    public int isAnserCorrect(int[] input) {
//        int[] answer = baseballModel.getAnswer();
//        int strike = 0;
//        int ball = 0;
//
//        for (int i = 0; i < input.length; i++) {
//            if (answer[i] == input[i]) {
//                strike++;
//            }
//            else if(input[i].include(answer)) ball++;
//        }
//        return strike, ball;
//    }
}
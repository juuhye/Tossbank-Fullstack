import java.util.Random;
import java.util.Scanner;

public class I_updown_game_1 {
    public static void main(String[] args) {
        Random rand = new Random();

        Scanner sc = new Scanner(System.in);
        int answer = rand.nextInt(100) + 1;

        int count = 0;

        System.out.println("숫자를 맞춰보세요! 1~100");

        while(true){
            if(!sc.hasNextInt()) {
                System.out.println("숫자만 입력해주세요!");
                sc.next();
                continue;
            }

            int guess = sc.nextInt();

            if(guess < 1 || guess > 100) {
                System.out.println("1~100까지만 입력해주세요");
                continue;
            }


            count++;

            if(guess == answer){
                System.out.println("정답입니다! \t 시도 횟수: " + count + "번");
                return;
            }else if(guess > answer) {
                System.out.println("Down \t 시도 횟수: " + count + "번");
            }else {
                System.out.println("Up \t 시도 횟수: " + count + "번");
            }
        }

    }
}

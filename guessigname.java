
import java.util.Random;
import java.util.Scanner;
import java.util.random.*;

class guessingGame {
    int secretNO;
    int attempt;

    guessingGame() {
        Random ran = new Random();
        secretNO = ran.nextInt(100) + 1;
        attempt = 0;
    }

    void startGame() {
        int guess;
        Scanner sc = new Scanner(System.in);

        System.out.println("==================");
        System.out.println("     Game Start      ");
        System.out.println("======================");

        do {
            guess = sc.nextInt();
            attempt++;

            if (guess > secretNO) {
                System.out.println("TOO HIGH");
            }

            else if (guess < secretNO) {
                System.out.println("TOO LOW");
            }

            else {
                System.out.println("CONGRATULATION YOU WON !");
                System.out.println("NO OF ATTEMPT: =" + attempt);
                System.out.println("THE SECRET NO WAS =" + secretNO);
            }

        } while (guess != secretNO);

        System.out.println("===================");
        System.out.println("       GAME OVER   ");
        System.out.println("============================");

        sc.close();
    }
}

public class guess {
    public static void main(String[] args) {
        guessingGame game = new guessingGame();
        game.startGame();
    }
}

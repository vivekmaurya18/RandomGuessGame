import java.util.Random;
import java.util.Scanner;

public class RandomGuessGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int secretNumber=random.nextInt(100)+1;
        int guess=0;
        int attempts=0;

        System.out.println("Welcom ! In The Guess Game");
        System.out.println("Only Guesses 1 to 100 numbers");

        do{
            System.out.println("Enter A Guess");

            guess= sc.nextInt();
            attempts++;

            if(guess<secretNumber){
                System.out.println("To Low !Try another Guess");
            } else if (guess>secretNumber){
                System.out.println("To High ! Try another guess");
            } else {
                System.out.println("Conguratulation! You Win");
            }
        } while(guess!=secretNumber);
        sc.close();

    }
}
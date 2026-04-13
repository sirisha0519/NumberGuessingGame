import java.util.Random;
import java.util.Scanner;

public class numberGuessuing {
    public static void main(String[] args) {
        Random ran = new Random();
        Scanner sc = new Scanner(System.in);

        int guess;
        int attempts=0;
        int randomNum = ran.nextInt(1,100);
        System.out.println("Guess the number between 1-10");
        do {
            System.out.print("Enter the number:");
            guess=sc.nextInt();
            attempts++;
            if(guess < randomNum)
                System.out.println("Too loww");
            else
                System.out.println("Too high");
            System.out.println(attempts);
        }while(guess != randomNum);
        System.out.println("you guess the number");
        sc.close();
    }
}
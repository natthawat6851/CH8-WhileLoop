import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class GuessNumber {
    public static void main(String[] args) {

    int score = 100;
    try(Scanner scanner = new Scanner(System.in)) {
        Random rand = new Random();
        int guess = rand.nextInt(100) + 1;
        int number;
        boolean isCorrect = false;
        
        while (!isCorrect) {
            System.out.println("Please Enter Guess Number : ");
            number = scanner.nextInt();
            if(number > guess) {
                System.out.println("Too Much!");
            }
            if(number < guess) {
                System.out.println("Less number!");
            }
            if(number == guess) {
                isCorrect = true;
            }
        }
    System.out.println("congratulation!");
    System.out.println("Your score is: " + score);
    }catch(InputMismatchException e) {
        System.out.println("Please enter a valid number!");
    }catch(Exception e) {
        System.out.println("An error occurred: " + e.getMessage());
    }
}
}

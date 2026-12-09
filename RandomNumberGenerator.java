import java.util.Random;
import java.util.Scanner;

/**
 * Class description.
 *
 * @author Cameron Love <cjlove@mtu.edu>
 * @author Grant Knoespel <gwknoesp@mtu.edu>
 * @date 11/11/2026
 */
public class RandomNumberGenerator {

    /**
     * Program picks a random number
     * User enters a number
     * Program determines if the user guessed correctly
     *
     * @return returns true if you win. Returns false if you lose. 
     * Allows the user to guess up to 3 times.
     */
    public boolean randomNumberGenerator(){
        int guesses = 2;
        System.out.print("Guess the random number between 1 and 1000. You have 3 guesses: ");
         Random random = new Random();
        int choice = random.nextInt(1000);
        while (true){ 
            Scanner scanner = new Scanner(System.in);
            String answer = scanner.next();
            //Find and fix the error (hint: try entering a character other than a number).
            int number = Integer.parseInt(answer);
            
            if (guesses > 0){
                if (number == choice){
                    scanner.close();
                    return true;
                }
                else if (number < choice){
                    System.out.println("Higher. Guess again.");
                    guesses -= 1;
                }

                else if (number > choice){
                    System.out.println("Lower. Guess again.");
                    guesses -= 1;
                }
            }
            else{
                scanner.close();
                return false;
            }
 
            
        }
    }
    
    /**
     * method description.
     *
     * @param args parameter description.
     */
    public static void main(String[] args) {
        RandomNumberGenerator runner = new RandomNumberGenerator();
        if (runner.randomNumberGenerator()) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
    }
}

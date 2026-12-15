package gr.example;
import org.apache.commons.lang3.RandomUtils;
import java.util.Scanner;

public class App 
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);
        int sameValueCounter = 0;
        int sumEqualsSevenCounter = 0;
        int totalSum = 0;
        double avgSum = 0;
        int maxSum = 0;
        int minSum = 12;
        double percentageDoubles = 0.0;
        int rollerCounter = 0;

        while (true) {
            int dice1 = 0;
            int dice2 = 0;

            System.out.println("""
                    
                    Welcome to dice roll simulator
                    
                    1) Roll the dice.
                    2) Show how many times both dice had the same value.
                    3) Show how many times the sum of the dice equals 7.
                    4) Show the average sum.
                    5) Show the minimum and maximum sum.
                    6) Show the percentage of doubles.
                    
                    Or press 0 to exit.
                    
                    Select one option:""");

            int input = scanner.nextInt();

            if (input == 0) {
                System.out.println("Thank you for using the application. \nGoodbye!");
                break;
            }

            switch (input) {
                case 1:
                    System.out.println("Select how many times you want to roll the dice: ");

                    int diceRollTimes = scanner.nextInt();

                    for (int i = 0; i < diceRollTimes; i++) {
                        dice1 = RandomUtils.insecure().randomInt(1, 7);
                        dice2 = RandomUtils.insecure().randomInt(1, 7);
                        System.out.printf("\nRoll %d: " + "\n dice 1: " + dice1 + "\n dice 2: " + dice2 + "\n", ++rollerCounter);

                        if (dice1 == dice2) {
                            sameValueCounter++;
                        }

                        if (dice1 + dice2 == 7) {
                            sumEqualsSevenCounter++;
                        }

                        totalSum += dice1 + dice2;
                        avgSum = (double) totalSum / rollerCounter;

                        if (dice1 + dice2 > maxSum) {
                            maxSum = dice1 + dice2;
                        }

                        if (dice1 + dice2 < minSum) {
                            minSum = dice1 + dice2;
                        }

                        percentageDoubles = ((double) sameValueCounter / rollerCounter) * 100;
                    }
                    continue;
                case 2:
                    System.out.println("The dice rolled the same value this many times: " + sameValueCounter);
                    continue;
                case 3:
                    System.out.println("The sum of the dice equals 7 was this many times: " + sumEqualsSevenCounter);
                    continue;
                case 4:
                    System.out.println("The average sum of the dice is: " + avgSum);
                    continue;
                case 5:
                    System.out.println("The max sum is: " + maxSum + "\nAnd the minimum sum is: " + minSum);
                    continue;
                case 6:
                    System.out.println("The percentage of the doubles is: " + percentageDoubles);
                    continue;
                default:
                    System.out.println("Wrong input please insert again.");
            }
        }

    }
}

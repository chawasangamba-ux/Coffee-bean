//import necessary resources
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
public class CoffeeCanProblem {
    //characters to represent white beans and black beans
    private static final char WHITE = 'W';
    private static final char BLACK = 'B';
    private static final Random rand = new Random();
    private static final Scanner scan = new Scanner(System.in);

    //main method
    public static void main(String[] args) {
        // Prompting user for number of black beans and white beans
        System.out.println("Number of white beans ");
        int whiteBeans = scan.nextInt();
        System.out.println("Number of black beans");
        int blackBeans = scan.nextInt();

        //Creating a list of characters to represent coffee can
        List<Character> can = new ArrayList<>();

        //for loops to fill the can with the set number of black and white beans
        for (int i = 0; i < whiteBeans; i++) {
            can.add(WHITE);
        }
        for (int i = 0; i < blackBeans; i++) {
            can.add(BLACK);
        }

        //Display initial can
        System.out.println("Initial can: " + can);

        // Run simulation
        while (can.size() > 1) {
            // Pick two random beans
            int i = rand.nextInt(can.size());
            char bean1 = can.remove(i);

            int j = rand.nextInt(can.size());
            char bean2 = can.remove(j);

            // Apply rules
            if (bean1 == bean2) {
                // Same color → discard both, add one BLACK
                can.add(BLACK);
            } else {
                // Different colors → discard BLACK, return WHITE
                can.add(WHITE);
            }

            //Display can at each step
            System.out.println("Step: removed " + bean1 + " and " + bean2 + ", can now: " + can);
         }

        // Final bean
        System.out.println("Final bean: " + can.get(0));

        // Theory check(prediction of final result checks the parity of white bean)
        if (whiteBeans % 2 == 0) {
            System.out.println("Prediction: Black (even number of whites)");
        } else {
            System.out.println("Prediction: White (odd number of whites)");
        }
    }
}
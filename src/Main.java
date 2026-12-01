import java.security.*;
import java.util.Arrays;
import java.util.Scanner;
import static java.lang.Math.*;
import static java.lang.Character.*;
public class Main {
    static Scanner input = new Scanner(System.in);
    static SecureRandom rand = new SecureRandom();

    static String[] menu = {
            "1- |Check Password Strength|",
            "2- |Generate Password|",
            "3- |Encrypt&Decrypt|",
            "4- |Decrypt Without Key|",
            "5- |Decrypt Estimation Time|",
            "6- |Exit|"
    };
    public static void main(String[] args) {
//        int x = rand.nextInt(input.nextInt());
//        System.out.println(x);


        do {
            // Takes and checks user choice
            int validChoice = checkUserChoice(inputInt(String.join("\n", menu) + "\nChoose Option |1 - 6|"));

            // Exiting The loop
            if (validChoice == 6){
                System.out.println("Exiting... Goodbye!");
                break;
            }
            // calling the program methods based on user choice
            switch (validChoice){
                // Choice 1 Calculates User password Score And Strength
                case 1 -> {

                }
            }
        }while (true);
    }

    // print message and returns user input
    public static String inputString(String msg){
        System.out.println(msg);
        return input.next();
    }
    public static int inputInt(String msg){
        System.out.println(msg);
        return input.nextInt();
    }
    public static float inputFloat(String msg){
        System.out.println(msg);
        return input.nextFloat();
    }
    public static double input(String msg){
        System.out.println(msg);
        return input.nextDouble();
    }
    //-------------------------------------

    // Loops till user types a valid choice from the program menu
    public static int checkUserChoice(int choice){
        int options = menu.length;
        boolean b = choice <= options && choice >= 1;
        while (!b){
            choice = inputInt("Please Enter A Valid Choice (1 - " + options + "):");
            b = choice <= options && choice >= 1;
        }
        return choice;
    }
}
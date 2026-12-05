import java.security.*;
import java.util.Scanner;
import static java.lang.Character.*;
public class Main {
    static Scanner input = new Scanner(System.in);
    static SecureRandom rand = new SecureRandom();

    static StringBuilder password = new StringBuilder();
    static StringBuilder encryptedPassword = new StringBuilder();

    static String[] menu = {
            "1- |Check Password Strength&Score|",
            "2- |Generate Password|",
            "3- |Encrypt&Decrypt|",
            "4- |Decrypt Without Key|",
            "5- |Exit|"
    };

    public static void main(String[] args) {
        securePassword();
    }

    //============ print message and returns user input =============
    public static String inputString(String msg){
        System.out.println(msg);
        return input.nextLine();
    }

    public static int inputInt(String msg){
        System.out.println(msg);
        return Integer.parseInt(input.nextLine());
    }

    public static float inputFloat(String msg){
        System.out.println(msg);
        return Float.parseFloat(input.nextLine());
    }

    public static double inputDouble(String msg){
        System.out.println(msg);
        return Double.parseDouble(input.nextLine());
    }

    public static void dashes(){
        System.out.println("===============================");
    }

    //Get user password
    //Note : No need for return here, StringBuilder is object acts like an array in referencing the address.
    public static String getValidPassword(){
        // Check Spaces and one char entered at least
        while (true){
            boolean hasSpace = false;
            String userInput = inputString("Enter Password : ");

            for (int i = 0; i < userInput.length(); i++){
                char c = userInput.charAt(i);

                if(isSpaceChar(c)) {
                    System.out.println("Spaces Are Not Allowed!");
                    hasSpace = true;
                    break;
                }
            }
            if (!hasSpace && !userInput.isEmpty())
                return userInput;
        }
    }

    // Loops till user types a valid choice from the program menu
    public static int checkUserChoice(int choice, int maxChoice){
        boolean b = choice <= maxChoice && choice >= 1;
        while (!b){
            choice = inputInt("Please Enter A Valid Choice (1 - " + maxChoice + "):");
            b = choice <= maxChoice && choice >= 1;
        }
        return choice;
    }

    //==================== Secure Password Program Utility =============================
    public static void securePassword(){
        do {
            // Takes and checks user choice
            int validChoice = checkUserChoice(inputInt(String.join("\n", menu) + "\nChoose Option |1 - 5|"), 5);

            // Exiting The loop if user chose the last choice which will be always |Exit|
            if (validChoice == menu.length){
                System.out.println("Exiting... Goodbye!");
                break;
            }

            switch (validChoice){
                // Choice 1 Calculates User password Score And Strength
                case 1 -> checkPassword();

                case 2 -> {
                    //Generate Password Using Secure Random Defined As rand
                    generatePass(inputInt("Enter Password Length : "));
                }

                case 3 -> {
                    System.out.println("1- |Encrypt|\n2- |Decrypt|");
                    int choice = checkUserChoice(inputInt("Choose option"), 2);

                    switch (choice){
                        case 1 -> {
                            // Encrypt  take user password first encrypt it  return it with  a key
                            password.setLength(0);
                            password.append(getValidPassword());
                            printPassword();
                            encryptPass();
                        }
                        case 2 -> {
                            // Decrypt take user encrypted password and key to decrypt it
                            decryptPassWithKey();
                        }
                    }
                }

                //Decrypt without key
                case 4 -> bruteForce();
            }
        }while (true);
    }
    //================= Choice 1 Methods =======================

    //============== Rule 1 =============
    public static boolean minLength(){
        return password.length() >= 8;
    }

    //============== Rule 2 =============
    public static boolean hasUpper(){
        for (int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if(isUpperCase(c))
                return true;
        }
        return false;
    }

    //============== Rule 3 =============
    public static boolean hasLower(){
        for (int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if (isLowerCase(c))
                return true;
        }
        return false;
    }

    //============== Rule 4 =============
    public static boolean hasDigit(){
        for (int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if (isDigit(c))
                return true;
        }
        return false;
    }

    //============== Rule 5 =============
    public static boolean hasSpecialChar(){
        for (int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            if(!isLetterOrDigit(c) && !isSpaceChar(c))
                return true;
        }
        return false;
    }

    public static int passScore(){
        boolean[] passwordRules = {
                minLength(),
                hasUpper(),
                hasLower(),
                hasDigit(),
                hasSpecialChar(),
        };

        int score = 0;
        for (boolean rule : passwordRules){
            score += rule ? 1 : 0;
        }
        return score;
    }

    public static String getPassStrength(int score){
        if (score == 5)
            return "Strong";
        else if (score >= 3)
            return "Medium";
        else
            return "Weak";
    }

    public static void checkPassword(){
        password.setLength(0);
        password.append(getValidPassword());
        int score = passScore();
        dashes();
        System.out.printf("Score : %d/5\n Strength %s\n", score, getPassStrength(score));
        System.out.println(password.toString());
        dashes();
    }
    //================= End Of Choice 1 Methods =======================

    //================= Choice 2 =======================
    public static void generatePass(int length){
        while (length < 8){
            length = inputInt("Minimum Length Must be 8!\nEnter Password Length : ");
        }
        do{
            password.setLength(0);

            String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
            String lower = "abcdefghijklmnopqrstuvwxyz";
            String digits = "0123456789";
            String special = "!@#$%^&*()-_=+<>?";
            String allChars = upper + lower + digits + special;

            for (int i = 0; i < length; i++){
                int randomIndex = rand.nextInt(allChars.length());
                char randomChar = allChars.charAt(randomIndex);

                password.append(randomChar);
            }
            if (passScore() < 5)
                System.out.println("Trying To Create Strong Password...");
        }while (passScore() != 5);
        dashes();
        System.out.printf("Your Password Is : \n%s\n", password.toString());
        dashes();
    }

    //================= End Of Choice 2 Methods =======================

    //=================  Choice 3 Methods =======================
    public static void generateKey(){
        key = rand.nextInt(1, 9);
    }

    static int key;
    public static void encryptPass(){
        encryptedPassword.setLength(0);
        generateKey();

        for (int i = 0; i < password.length(); i++){
            char c = password.charAt(i);
            int cipheredASCII = c + key;

            encryptedPassword.append((char) cipheredASCII);
        }
        printEncryptedPassAndKey();
    }

    public static void printEncryptedPassAndKey(){
        dashes();
        System.out.printf("Your Encrypted Password : %s\n Your Key : %d\n", encryptedPassword.toString(), key);
        dashes();
    }

    public static void printPassword(){
        System.out.printf("Your Password : %s\n", password.toString());
    }

    public static int getKey(){
        return inputInt("Enter The CIPHER KEY : ");
    }

    public static void decryptPassWithKey(){
        encryptedPassword.setLength(0);
        encryptedPassword.append(inputString("Enter Your Encrypted Password : "));
        key = getKey();

        StringBuilder decryptedPassContainer = new StringBuilder();
        for(int i = 0; i < encryptedPassword.length(); i++){
            char c = encryptedPassword.charAt(i);
            int decryptedChar = c - key;

            decryptedPassContainer.append((char) decryptedChar);
        }
        dashes();
        System.out.printf("Your Decrypted Password Is : %s\n", decryptedPassContainer.toString());
        dashes();
    }
    //================= End Of Choice 3 Methods =======================

    //=================  Choice 4 Methods =======================
    public static void bruteForce(){

    }
    //================= End Of Secure Password Utility Methods =======================

}

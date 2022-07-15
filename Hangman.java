import java.util.Scanner;

public class Hangman {

    public static String[] words = { "ant", "baboon", "badger", "bat", "bear", "beaver", "camel",
            "cat", "clam", "cobra", "cougar", "coyote", "crow", "deer",
            "dog", "donkey", "duck", "eagle", "ferret", "fox", "frog", "goat",
            "goose", "hawk", "lion", "lizard", "llama", "mole", "monkey", "moose",
            "mouse", "mule", "newt", "otter", "owl", "panda", "parrot", "pigeon",
            "python", "rabbit", "ram", "rat", "raven", "rhino", "salmon", "seal",
            "shark", "sheep", "skunk", "sloth", "snake", "spider", "stork", "swan",
            "tiger", "toad", "trout", "turkey", "turtle", "weasel", "whale", "wolf",
            "wombat", "zebra" };

    public static String[] gallows = { "+---+\n" +
            "|   |\n" +
            "    |\n" +
            "    |\n" +
            "    |\n" +
            "    |\n" +
            "=========\n",

            "+---+\n" +
                    "|   |\n" +
                    "O   |\n" +
                    "    |\n" +
                    "    |\n" +
                    "    |\n" +
                    "=========\n",

            "+---+\n" +
                    "|   |\n" +
                    "O   |\n" +
                    "|   |\n" +
                    "    |\n" +
                    "    |\n" +
                    "=========\n",

            " +---+\n" +
                    " |   |\n" +
                    " O   |\n" +
                    "/|   |\n" +
                    "     |\n" +
                    "     |\n" +
                    " =========\n",

            " +---+\n" +
                    " |   |\n" +
                    " O   |\n" +
                    "/|\\  |\n" + // if you were wondering, the only way to print '\' is with a trailing escape
                                  // character, which also happens to be '\'
                    "     |\n" +
                    "     |\n" +
                    " =========\n",

            " +---+\n" +
                    " |   |\n" +
                    " O   |\n" +
                    "/|\\  |\n" +
                    "/    |\n" +
                    "     |\n" +
                    " =========\n",

            " +---+\n" +
                    " |   |\n" +
                    " O   |\n" +
                    "/|\\  |\n" +
                    "/ \\  |\n" +
                    "     |\n" +
                    " =========\n" };

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String randWord = randomWord(words);
        System.out.println(randWord);

        char[] placeHolder = new char[randWord.length()];
        for (int i = 0; i < placeHolder.length; i++) {
            placeHolder[i] = '_';
        }

        char[] wrongGuess = { ' ', ' ', ' ', ' ', ' ', ' ', ' ' };

        // need a while loop
        int count = 0;

        while (true) {

            int charCount = 0;
            String guess0 = scan.nextLine();
            char guess = guess0.charAt(0);

            boolean guessResult = checkGuess(guess, randWord);
            System.out.println(guessResult);

            if (guessResult) {
                placeHolder = updatePlaceholders(guess, randWord, placeHolder);
            }

            printPlaceholders(placeHolder);

            System.out.print("\n");
            System.out.print("\n");
            if (!guessResult) {
                wrongGuess[count] = guess;
                printMissedGuesses(wrongGuess);
                count++;
            }

            for (int i = 0; i < placeHolder.length; i++) {
                if (placeHolder[i] == '_') {
                    charCount++;
                }
            }
            if (count >= 7) {
                System.out.println("\nRip");
                System.out.println("The word was: " + randWord);
                break;
            }

            if (count < 7 && charCount == 0) {
                System.out.println("Well done!");

                break;
            }

            System.out.print("\n");
            System.out.print("\n");
            System.out.print(gallows[count]);

            // end of while loop

        }

    }

    // Required functions

    public static String randomWord(String[] words) {
        double rand1 = Math.random();
        double length = words.length;

        int rand2 = (int) (rand1 * length);
        return words[rand2];

    }

    public static boolean checkGuess(char guess, String randWord) {
        boolean result = false;

        for (int i = 0; i < randWord.length(); i++) {

            char c = randWord.charAt(i);
            if (guess == c) {
                result = true;

            }
        }

        return result;

    }

    public static char[] updatePlaceholders(char guess, String randWord, char[] placeHolder) {

        for (int i = 0; i < randWord.length(); i++) {
            char c = randWord.charAt(i);
            if (c == guess) {
                placeHolder[i] = guess;
            }
        }

        return placeHolder;
    }

    public static void printPlaceholders(char[] placeHolder) {

        for (int i = 0; i < placeHolder.length; i++)
            System.out.print(placeHolder[i] + " ");
    }

    public static void printMissedGuesses(char[] wrongGuess) {

        for (int i = 0; i < 7; i++) {
            System.out.print(wrongGuess[i]);
        }

    }
}

package classes.utils;

import java.util.Scanner;

public class UserInputHelpers {
    public static int getIntegerValueFromUser ( Scanner inputScanner ) {
        String userInputStr = inputScanner.nextLine().trim();
        return Integer.parseInt(userInputStr);
    }
    public static double getDoubleValueFromUser ( Scanner inputScanner ) {
        String userInputStr = inputScanner.nextLine().trim();
        return Double.parseDouble(userInputStr);
    }
}

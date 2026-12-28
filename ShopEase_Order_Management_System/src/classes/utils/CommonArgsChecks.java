package classes.utils;

public class CommonArgsChecks {
    // Checks if the entered string is not null nor blank
    public static boolean isInvalidStringArg(String str) {
        return ( str == null ) || ( str.isBlank() );
    }

    // Checks if the entered string only contains digits
    public static boolean isInvalidDigitString(String str) {
        if ( isInvalidStringArg(str) ) {
            return true;
        }

        for ( int index = 0; index < str.length(); index++ ) {
            char ch = str.charAt(index);
            if ( ch < '0' || ch > '9' ) {
                return true;
            }
        }

        return false;
    }
}

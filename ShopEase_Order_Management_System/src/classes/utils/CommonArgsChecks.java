package classes.utils;

public class CommonArgsChecks {
    public static boolean isInvalidStringArg(String str) {
        return ( str == null ) || ( str.isBlank() );
    }
}

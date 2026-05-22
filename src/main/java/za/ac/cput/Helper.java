package za.ac.cput;

import java.util.regex.Pattern;

public class Helper {

    public static boolean isNullOrEmpty(String str){
        return str == null || str.isEmpty();
    }

    public static boolean isValidEmail (String email) {
        return isValidEmailWithRegex(email);
    }

    private static boolean isValidEmailWithRegex(String email){
      String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
      return Pattern.matches(regex,email);
    }
}

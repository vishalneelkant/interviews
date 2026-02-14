package org.vishal.practice.strings;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PasswordChecker {

    public static void main(String[] args) {
        String strongPassword = "Tan@131096";
        String weakPassword = "abcd";

        System.out.println(isPasswordStrong(strongPassword));
        System.out.println(isPasswordStrong(weakPassword));
    }

    private static boolean isPasswordStrong(String pass) {
        String regex = "^" //beginning of string
                + "(?=.*[a-z])" //atleast 1 lowercase character
                + "(?=.*[A-Z])" //atleast 1 uppercase character
                + "(?=.*\\d)" //atleast 1 digit
                + "(?=.*[@$!%*?&])" //atleast 1 special character
                + "[A-Za-z\\d@$!%*?&]"
                + "{8,}"
                + "$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(pass);

        return matcher.matches();
    }
}

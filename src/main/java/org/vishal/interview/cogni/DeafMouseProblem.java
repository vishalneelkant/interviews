package org.vishal.interview.cogni;

public class DeafMouseProblem {

    public static int deafMouseCounter(String townString) {
        String town = townString.replaceAll("\\s+", "");

        int piperIndex = town.indexOf('P');
        if(piperIndex == -1) {
            return 0;
        }

        int deafMice = 0;
         //handle left side
        if(piperIndex != 0) {
            for (int i = 0; i < piperIndex - 1; i = i + 2) {
                if(town.charAt(i) != '~') {
                    deafMice++;
                }
            }
        }

        //handle right side
        if(piperIndex != town.length() - 1) {
            for (int i = piperIndex + 1; i < town.length(); i = i + 2) {
                if(town.charAt(i) != 'O') {
                    deafMice++;
                }
            }
        }

        return deafMice;
    }

    public static void main(String[] args) {
        System.out.println("For pattern - ~O~O~O~OP Deaf mice - " + deafMouseCounter("~O~O~O~OP"));
        System.out.println("For pattern - P O~ O~ ~O O~ Deaf mice - " + deafMouseCounter("P O~ O~ ~O O~"));
        System.out.println("For pattern - O~O~O~~OP~OO~~OO~ Deaf mice - " + deafMouseCounter("~O~O~O~OP~OO~~OO~"));
    }
}

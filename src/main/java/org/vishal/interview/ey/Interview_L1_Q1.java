package org.vishal.interview.ey;

public class Interview_L1_Q1 {
    public static void main(String[] args) {
        String input = "Tanaya";
        //output - t ta tan tana tanay tanaya
        StringBuilder output = new StringBuilder();
        int index = 0;
        while(index <= input.length()) {
            output.append(input.substring(0,index));
            output.append(" ");
            index ++;
        }
        System.out.println(output);
    }
}

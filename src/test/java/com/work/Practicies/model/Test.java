package com.work.Practicies.model;
import java.util.ArrayList;
import java.util.List;

public class Test {

	public static String notReplace(String str) {
        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < str.length()) {
            // Check if "is" starts at position i
            if (i + 1 < str.length() && str.charAt(i) == 'i' && str.charAt(i + 1) == 's') {
                boolean beforeIsLetter = (i > 0 && Character.isLetter(str.charAt(i - 1)));
                boolean afterIsLetter = (i + 2 < str.length() && Character.isLetter(str.charAt(i + 2)));
                if (!beforeIsLetter && !afterIsLetter) {
                    result.append("is not");
                    i += 2; // Skip past "is"
                    continue;
                }
            }
            // Otherwise, just copy the current character
            result.append(str.charAt(i));
            i++;
        }

        return result.toString();
    }
	
	public static void main(String[] args) throws InterruptedException {
		String ans=notReplace("is-is2");
		System.out.println("Ans : "+ans);
	}
}

package com.vai;

public class Palindrom {
    /**
     * Checks if a given string is a palindrome.
     * A palindrome reads the same forwards and backwards.
     *
     * @param str The string to check.
     * @return true if the string is a palindrome, false otherwise.
     */
    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Doubles each element in the input array.
     *
     * @param data The array to process.
     */
    public static void processData(int[] data) {
        for (int i = 0; i < data.length; i++) {
            data[i] = data[i] * 2;
        }
    }
}

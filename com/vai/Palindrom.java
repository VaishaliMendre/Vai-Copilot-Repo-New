
package com.vai;
public class Palindrom
{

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

        /**
         * This while loop checks if the characters at the left and right
         * indices are the same.
         * If they are not the same, the string is not a palindrome,
         * and it returns false.
         * If they are the same, it moves the left index forward and the right index backward.
         */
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

    public static void main(String[] args) {
        // Test isPalindrome
        String testStr = "level";
        System.out.println("Is '" + testStr + "' a palindrome? " + isPalindrome(testStr));

        // Test processData
        int[] data = {1, 2, 3, 4};
        processData(data);
        System.out.print("Processed data: ");
        for (int num : data) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

package com.vai;

import org.junit.Assert;
import org.junit.Test;

public class PalindromTest {
    @Test
    public void testIsPalindromeTrue() {
        Assert.assertTrue(Palindrom.isPalindrome("level"));
        Assert.assertTrue(Palindrom.isPalindrome("madam"));
        Assert.assertTrue(Palindrom.isPalindrome("a"));
    }

    @Test
    public void testIsPalindromeFalse() {
        Assert.assertFalse(Palindrom.isPalindrome("hello"));
        Assert.assertFalse(Palindrom.isPalindrome("world"));
    }

    @Test
    public void testProcessData() {
        int[] data = {1, 2, 3};
        Palindrom.processData(data);
        Assert.assertArrayEquals(new int[]{2, 4, 6}, data);
    }
}

package com.codeprep;

/*
* Valid Palindrome II asks whether a given string can become a palindrome after removing at most one character,
* and requires returning whether such a valid palindrome exists.*/

public class ValidPalindromeTwo {

    public static boolean isPalindrome(String string) {

        char [] arr = string.toCharArray();
        int left = 0;
        int right = arr.length - 1;

        while(left < right){
            if (arr[left] == arr[right]) {
                left++;
                right--;
            } else {
                return isSubStringPalindrome(string, left + 1, right) || isSubStringPalindrome(string, left, right - 1);
            }
        }
        return true;
    }

    public static boolean isSubStringPalindrome(String string, int left, int right){

        while(left < right){
            if(string.charAt(left) != string.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

/*
Name: Karan Modi
Date: 10/2/2025
Description: Takes input of even and off numbers, and then slices it to find the even and odd numbers using math and methods
*/

import java.util.Scanner; // imports scanner

public class EvenOddSplitter {

        public static Scanner scanner = new Scanner(System.in); // input

        public static String getInput(String prompt) {
        System.out.print(prompt); //Gets string input
        return scanner.nextLine();
        }

        public static void getOdds(int[] nums) { // odd method
            int[] odds = new int[nums.length]; // makes odd array with number array length
            System.out.print("Odds: ");
            for (int x: nums) { // for numbers in num length 
                if (nums[x-1] % 2 == 1) { // checks for index of the number -1 because of us using the length, then checks if the remainder is 1 to check if its an odd number or not
                    odds[x-1] = nums[x-1]; // sets value to nums value
                    System.out.print( odds[x-1]+" ");
                }
            }
         System.out.println();
        }

        public static void getEvens(int[] nums) { // even method
            int[] evens = new int[nums.length]; // makes even array with number array length
            System.out.print("Evens: ");
            for (int x: nums) {
                if (nums[x-1] % 2 == 0) { //Same thing with odd method but checks if remainder is 0 for even number
                    evens[x-1] = nums[x-1];
                    System.out.print( evens[x-1]+" ");
                    }
                }
            System.out.println();
        }

        public static void main(String[] args){
            String integers = getInput("Enter 15 integers with one space between each integer: "); //input

            String[] numbers = integers.split(" "); //splits the string into an array with spaces
            
            int[] nums = new int[numbers.length]; //creates array of split string
            for (int i = 0; i < nums.length; i++) {
                int n1 = Integer.parseInt(numbers[i]); //turns strings into integers in the array
                nums[i] = n1; //assigns int value to array indexes
            }
            getEvens(nums);
            getOdds(nums);
        }
}
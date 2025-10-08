/*
Name: Karan Modi
Date: 10/2/2025
Description: Takes input of many numbers, and returns the difference of the largest and smaller numbers
*/

import java.util.Scanner; // imports scanner

public class Maxdifference {

        public static Scanner scanner = new Scanner(System.in); // input

        public static String getInput(String prompt) {
        System.out.print(prompt); //Gets string input
        return scanner.nextLine();
        }


        public static void Difference(int[] nums) { // Difference method
            int max = nums[0]; // assigns max and min to the starting index to see if the future values will be less than or greater
            int min = nums[0];

            for (int i = 0; i <nums.length; i++) {
                if (nums[i]> max) { // checks if the index value is greater than max
                    max = nums[i];
                }
            }

            for (int i = 0; i <nums.length; i++) {
                if (nums[i] < min) { // checks if the index value is less than min
                    min = nums[i];
                }
            }
            int difference = max - min; // final max value
            System.out.println("The maximum difference is: " + difference);
        }

        public static void main(String[] args){
            String integers = getInput("Enter integers (atleast 2) to find the difference: "); //input

            String[] numbers = integers.split(" "); //splits the string into an array with spaces
            
            int[] nums = new int[numbers.length]; //creates array of split string
            for (int i = 0; i < nums.length; i++) {
                int n1 = Integer.parseInt(numbers[i]); //turns strings into integers in the array
                nums[i] = n1; //assigns int value to array indexes
            }
            Difference(nums); // calls method
        }
}
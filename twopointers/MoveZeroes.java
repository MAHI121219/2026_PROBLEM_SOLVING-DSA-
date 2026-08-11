package twopointers;

import java.util.Scanner;

public class MoveZeroes {

    public static void moveZeroes(int[] nums) {
        int n = nums.length;
        int s = 0;
        int f = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                int temp = nums[s];
                nums[s] = nums[f];
                nums[f] = temp;
                s++;
            }
            f++;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        moveZeroes(nums);

        System.out.print("Array after moving zeroes: ");
        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }

        sc.close();
    }
}

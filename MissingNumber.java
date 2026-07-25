public class MissingNumber {

    public static void main(String[] args) {

        // Input array
        int[] nums = {3, 0, 1};

        int n = nums.length;

        // Sum of numbers from 0 to n
        int total = n * (n + 1) / 2;

        // Sum of array elements
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }

        // Missing number
        int missing = total - sum;

        System.out.println("Missing Number = " + missing);
    }
}

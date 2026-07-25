public class SignOfProduct {

    public static void main(String[] args) {

        // Input array
        int[] nums = {-1, -2, -3, -4, 3, 2, 1};

        int sign = 1;

        // Check each number
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 0) {
                sign = 0;
                break;
            }

            if (nums[i] < 0) {
                sign = sign * -1;
            }
        }

        System.out.println("Sign of Product = " + sign);
    }
} 

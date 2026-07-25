public class MaxSubArray {
    public static int maxSum(int[] arr, int k) {
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
         int maxSum = windowSum;
         for (int i = k; i < arr.length; i++) {
            windowSum = windowSum - arr[i - k] + arr[i];
            maxSum = Math.max(maxSum, windowSum);
        }
           return maxSum;
    }
        public static void main(String[] args) {
         int[] arr = {2, 1, 5, 1, 3, 2};
         System.out.println("Maximum Sum: " + maxSum(arr, 3));
    }
}
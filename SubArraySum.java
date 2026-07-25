public class SubArraySum {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        int sum = 0;

        for (int i = 1; i <= 2; i++) {
            sum += nums[i];
        }

        System.out.println(sum);
    }
}

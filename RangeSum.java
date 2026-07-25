class RangeSum {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        int left = 1, right = 3;
        int sum = 0;

        for (int i = left; i <= right; i++) {
            sum += nums[i];
        }

        System.out.println(sum);
    }
}
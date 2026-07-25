import java.util.*;

public class Permutations {

    public static void backtrack(int[] nums, boolean[] used,
                                 List<Integer> list,
                                 List<List<Integer>> result) {

        if (list.size() == nums.length) {
            result.add(new ArrayList<>(list));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i])
                continue;

            used[i] = true;
            list.add(nums[i]);

            backtrack(nums, used, list, result);

            list.remove(list.size() - 1);
            used[i] = false;
        }
    }

    public static List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        System.out.println(permute(nums));
    }
} 

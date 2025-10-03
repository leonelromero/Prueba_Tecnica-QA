package co.com.selenium.logic;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static int[] findPair(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{complement, nums[i]};
            }
            map.put(nums[i], i);
        }
        return null;
    }
}

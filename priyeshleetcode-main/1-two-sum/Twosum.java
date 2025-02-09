import java.util.*;

class Twosum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            if (map.containsKey(target - x)) {
                return new int[]{map.get(target - x), i};
            }
            map.put(x, i);
        }
        throw new IllegalArgumentException("No two sum solution");  
    }

    public static void main(String[] args) {
        Twosum s = new Twosum();
        int[] nums = new int[]{2,11,15,7,8,9,10};   
        int target = 9;
        int[] result = s.twoSum(nums, target);
        System.out.println(result[0] + " " + result[1]);

    }
}
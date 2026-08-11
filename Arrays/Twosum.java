package Arrays;

import java.util.*;

class Twosum{
    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int required = target - nums[i];

            if (map.containsKey(required)) {
                System.out.println(map.get(required) + " " + i);
                return;
            }

            map.put(nums[i], i);
        }
    }
}
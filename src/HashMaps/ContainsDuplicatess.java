package HashMaps;

import java.util.HashMap;

public class ContainsDuplicatess {
    public static void main(String[] args) {
        class Solution {
            public boolean containsDuplicate(int[] nums) {
                HashMap<Integer, Integer> list = new HashMap<>();
                for (int num : nums) {
                    if (list.containsKey(num)) {
                        return true;
                    }
                    list.put(num, 1);
                }
                return false;

            }
        }
    }
}

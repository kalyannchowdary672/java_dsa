package HashMaps;

import java.util.HashMap;

public class LongestConsecutive {
    public static void main(String[] args) {
        class Solution {
            public int longestConsecutive(int[] nums) {
                int max = 0;
                HashMap<Integer,Boolean> SeenMap = new HashMap<>();
                for( int num : nums){
                    SeenMap.put(num,Boolean.FALSE);
                }
                for( int num:nums){
                    int currLength = 1;

                    int nextNum = num + 1;
                    while(SeenMap.containsKey(nextNum) && SeenMap.get(nextNum) == false){
                        currLength++;
                        SeenMap.put(nextNum,Boolean.TRUE);
                        nextNum++;
                    }
                    int PreNum = num - 1;
                    while(SeenMap.containsKey(PreNum) && SeenMap.get(PreNum) == false){
                        currLength++;
                        SeenMap.put(PreNum,Boolean.TRUE);
                        PreNum--;
                    }
                    max = Math.max(max,currLength);
                }
                return max;


            }
        }
    }
}

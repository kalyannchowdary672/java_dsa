package HashMaps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Arrays;

public class GroupAnagrams {
    public static void main(String[] args) {


        class Solution {
            public List<List<String>> groupAnagrams(String[] strs) {

                HashMap<String, List<String>> map = new HashMap<>();

                for (String word : strs) {

                    char[] chars = word.toCharArray();

                    Arrays.sort(chars);

                    String key = new String(chars);

                    if (!map.containsKey(key)) {
                        map.put(key, new ArrayList<>());
                    }

                    map.get(key).add(word);
                }

                return new ArrayList<>(map.values());
            }
        }
    }

}

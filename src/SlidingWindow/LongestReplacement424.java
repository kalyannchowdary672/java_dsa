package SlidingWindow;

public class LongestReplacement424 {
    public static void main(String[] args) {
        class Solution {
            public int characterReplacement(String s, int k) {

                int n = s.length();
                int maxLen = 0;
                for( int i = 0 ; i < n ; i++ ){
                    int[] freq = new int[26];
                    int maxFreq = 0;
                    for(int j = i ; j < n ; j++){
                        freq[s.charAt(j) - 'A']++;
                        maxFreq = Math.max(maxFreq,freq[s.charAt(j) - 'A']);
                        int winLen = j - i + 1;
                        int replaceNeed = winLen - maxFreq;

                        if(replaceNeed <= k){
                            maxLen = Math.max(maxLen,winLen);
                        }else{
                            break;
                        }

                    }
                }
                return maxLen;

            }
        }
    }
}

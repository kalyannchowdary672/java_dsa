package LeetcodeRecursionProblems;

public class CountGoodNumbers {
    class Solution {
        static final long MOD = 1000000007;
        public int countGoodNumbers(long n) {
            long even = (n + 1)/2;
            long odd = n/2;

            long ans = (pow(5,even)* pow(4,odd)) % MOD;
            return (int) ans;

        }
        public long pow(long base,long exp){
            long result = 1;
            while (exp > 0) {
                if ((exp & 1) == 1) {
                    result = (result * base) % MOD;
                }

                base = (base * base) % MOD;
                exp >>= 1;
            }

            return result;
        }

    }
}

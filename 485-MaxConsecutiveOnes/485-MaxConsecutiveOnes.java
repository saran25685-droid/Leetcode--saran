// Last updated: 18/12/2026, 11:33:43
1
2class Solution {
3    public int findMaxConsecutiveOnes(int[] nums) {
4        int b = 0;
5        int maxl = 0;
6
7        for(int i = 0; i < nums.length; i++) {
8            if(nums[i] == 1) {
9                b++;
10                maxl = Math.max(maxl, b);
11            } else {
12                b = 0;
13            }
14        }
15
16        return maxl;
17    }
18}
19
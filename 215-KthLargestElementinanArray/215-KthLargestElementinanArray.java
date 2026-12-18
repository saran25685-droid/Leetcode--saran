// Last updated: 18/12/2026, 10:20:07
1
2import java.util.Arrays;
3
4class Solution {
5    public int findKthLargest(int[] nums, int k) {
6        Arrays.sort(nums);
7
8        return nums[nums.length-k];
9    }
10}
11
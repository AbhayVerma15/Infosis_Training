public class Main {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        int k = 3;

        Solution obj = new Solution();
        System.out.println(obj.subarraySumEqualsK(nums, k));
    }
}

class Solution {
    public int subarraySumEqualsK(int[] nums, int k) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;

            for (int j = i; j < nums.length; j++) {
                sum += nums[j];

                if (sum == k) {
                    count++;
                }
            }
        }

        return count;
    }
}
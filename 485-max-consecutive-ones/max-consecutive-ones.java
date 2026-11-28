class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int cnt = 0, temp = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                temp++;
                cnt = Math.max(cnt, temp);
            } else {
                temp = 0;
            }
        }
        return cnt;
    }
}

public class Test {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = new int[]{1, 0, 1, 1, 0, 1};
        System.out.println(solution.findMaxConsecutiveOnes(nums));
    }
}




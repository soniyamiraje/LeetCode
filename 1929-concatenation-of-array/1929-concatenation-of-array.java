class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[nums.length * 2];
        int pos = 0;
        for (int i = 0; i < nums.length; i++){
            ans[pos] = nums[i];
            pos++;
        }
        for (int i = 0; i < nums.length; i++){
            ans[pos] = nums[i];
            pos++;
        }

        return ans;
    }
}
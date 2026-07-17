class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] products = new int[nums.length];
        Arrays.fill(products, 1);

        int[] suffix = new int[nums.length];
        int[] prefix = new int[nums.length];
        int product = 1;

        for (int i = 0; i < nums.length; i++) {
            prefix[i] = product;
            product *= nums[i];
        }

        product = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            suffix[i] = product;
            product *= nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            products[i] = prefix[i] * suffix[i];
        }

        return products;

    }
}
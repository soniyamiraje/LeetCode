class Solution {
    public int[] sortArray(int[] nums) {
        quickSort(nums, 0, nums.length - 1);

        return nums;
    }

    public void quickSort(int[] nums, int si, int ei) {
        if (si >= ei) {
            return;
        }

        Random random = new Random();
        int randomIndex = random.nextInt(ei - si + 1) + si;
        int temp = nums[randomIndex];
        nums[randomIndex] = nums[ei];
        nums[ei] = temp;
        int pvtIdx = partition(nums, si, ei);
        quickSort(nums, si, pvtIdx - 1);
        quickSort(nums, pvtIdx + 1, ei);
    }

    public int partition(int[] nums, int si, int ei) {
        int pivot = nums[ei];
        int i = si - 1;

        for (int j = si; j < ei; j++) {
            if (nums[j] < pivot) {
                i++;
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
            }
        }

        i++;
        int temp = pivot;
        nums[ei] = nums[i];
        nums[i] = temp;

        return i;
    }

}
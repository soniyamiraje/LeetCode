class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int j = n - 1;
        int i = m - 1;
        int k = nums1.length - 1;

        while(j >= 0 && i >= 0){
            if(nums2[j] > nums1[i]){
                nums1[k] = nums2[j];
                k--; j--;
            }
            else{
                nums1[k] = nums1[i];
                k--; i--;
            }
        }

        while(i >=0){
            nums1[k] = nums1[i];
            k--; i--;
        }

        while(j >= 0){
            nums1[k] = nums2[j];
            k--; j--;
        }

    }
}
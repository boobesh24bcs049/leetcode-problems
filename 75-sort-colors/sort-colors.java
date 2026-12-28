class Solution {
    public void sortColors(int[] nums) {
        int freq[] = new int[3];

        for(int i:nums) freq[i]++;

        int k=0;

        for(int i=0;i<3;i++){
            for(int j=0;j<freq[i];j++){
                nums[k++]=i;
            }
        }
    }
}
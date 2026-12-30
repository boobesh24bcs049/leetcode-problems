import java.util.*;
class Solution {
    public int majorityElement(int[] nums) {
        int c=nums[0];
        int v=1;
        for(int i=1;i<nums.length;i++){
            if(v==0) c=nums[i];
            if(c==nums[i]) v++;
            else v--;
        }
        return c;
    }
}
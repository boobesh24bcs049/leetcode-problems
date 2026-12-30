import java.util.*;
class Solution {
    public int majorityElement(int[] nums) {
        int n= nums.length;
        Hashtable<Integer,Integer> ht= new Hashtable<>();

        for(int i:nums) ht.put(i,ht.getOrDefault(i, 0) + 1);

        for(Map.Entry<Integer,Integer> i: ht.entrySet()){
            if(i.getValue()>n/2) return i.getKey();
        }
        return 0;
    }
}
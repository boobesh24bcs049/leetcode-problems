class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int freq[]=new int[101];
        List<Integer> result= new ArrayList<>();

        for(int a:bulbs) freq[a]++;
        for(int i=1;i<101;i++){
            if(freq[i]%2==1){
                result.add(i);
            }
        }

        return result;

    }
}
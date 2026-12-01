class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer, Integer> res = new HashMap<>();
        for(int i : nums){
            res.put(i, res.getOrDefault(i,0)+1);

        }
        int m = res.get(nums[0]);
        int count=0;
        for(int i : res.values()){
            if(i>m){
                m=i;
            }
        }
        for(int i : res.values()){
            if(m==i){
                count+=i;
            }
        }
        return count;
        
    }
}
class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        HashMap<Integer , Integer > res = new HashMap<>();
        for(int i : nums){
            while(i>0){
                int digi = i%10;
                res.put(digi, res.getOrDefault(digi,0)+1);
                i = i/10;
            }
        }
        int m =  res.getOrDefault(digit,0);
        return m;
        
    }
}
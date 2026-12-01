class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        HashMap<Integer,Integer> res = new HashMap<>();
        for(int i :nums){
            res.put(i,res.getOrDefault(i,0)+1);
        }
        for (Map.Entry<Integer, Integer> entry : res.entrySet()) {
            if (entry.getValue() > 1) {
                result.add(entry.getKey());
            }
        }
        return result;
        
    }
}
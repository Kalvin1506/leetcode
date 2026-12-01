class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character , Integer> res = new HashMap<>();
        char[] arr = s.toCharArray();
        for(char c : arr){
            res.put(c,res.getOrDefault(c,0)+1);

        }
        boolean result =true;
        List<Integer> ar = new ArrayList<>();
        int val = res.get(s.charAt(0));
        for(int i :res.values()){
           if(val!=i){
            return false;
           }
        }
        return result;
    }
}
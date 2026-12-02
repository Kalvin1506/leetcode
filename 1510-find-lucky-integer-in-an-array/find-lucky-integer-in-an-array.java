class Solution {
    public int findLucky(int[] arr) {
        int maxluck =-1;
        HashMap<Integer , Integer> res = new HashMap<>();
        for(int i : arr){
            res.put(i,res.getOrDefault(i,0)+1);
        }
        for(int i : arr){
            int temp = res.getOrDefault(i,0);
            if(i==temp){
                maxluck = Math.max(i,maxluck);
            }
        }
        return maxluck;
    }
}
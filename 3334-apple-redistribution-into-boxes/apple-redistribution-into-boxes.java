class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int count=0;
        int sum=0;
        Arrays.sort(capacity);
        for(int i : apple){
            sum+=i;
        }
        for(int i =capacity.length-1;i>=0;i--){
            count++;
            
            if(sum<=capacity[i]){
                return count;
            }
            sum = sum-capacity[i];
        }
        return count;
        
    }
}
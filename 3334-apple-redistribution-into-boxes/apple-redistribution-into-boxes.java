class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int count=0;
        int sum=0;
        PriorityQueue<Integer> p = new PriorityQueue<>(Collections.reverseOrder());
        for(int i :capacity){
            p.offer(i);
        }
        //Arrays.sort(capacity);
        for(int i : apple){
            sum+=i;
        }
        while(!p.isEmpty()){
            int cur = p.poll();
            count++;
            if(sum<=cur){
                return count;
            }
            sum = sum-cur;
        }
        /*
        for(int i =capacity.length-1;i>=0;i--){
            count++;
            
            if(sum<=capacity[i]){
                return count;
            }
            sum = sum-capacity[i];
        }*/
        return count;
        
    }
}
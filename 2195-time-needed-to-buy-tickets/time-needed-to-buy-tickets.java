class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q = new LinkedList<>();
        int count=0;
        int n = tickets.length;
        for(int i =0;i<n;i++){
            //int index=(k+i)%n;
            q.offer(i);
            //count++;
        }

        while(!q.isEmpty()){
            int curr = q.poll();
            tickets[curr]--;
            count++;
            if(curr ==k && tickets[curr]==0){
                return count;
            }
            if(tickets[curr]>0){
                q.offer(curr);
            }
        }
        return count;


        


        
    }
}
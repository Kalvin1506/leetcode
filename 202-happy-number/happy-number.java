class Solution {
    public boolean isHappy(int n) {
        while(n>=9){
            int sum =0;
            int m =n;
            while (m!=0){
                int rem = m%10;
                sum+= rem*rem;
                m= m/10;
            }
            n= sum;
        }
        if(n==1||n==7){
            return true;
        }
        return false;
    }
}
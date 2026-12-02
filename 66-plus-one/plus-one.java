import java.math.BigInteger;
class Solution {
    public int[] plusOne(int[] digits) {
       // int num =0;
        StringBuilder s = new StringBuilder();
        for(int i: digits){
            s.append(i);
        }
        //int newnum = num+1;
        BigInteger num = new BigInteger(s.toString());
        BigInteger newNum = num.add(BigInteger.ONE);
        String str = newNum.toString();
        int[] arr = new int[str.length()];
        for(int i =0;i<str.length();i++){
            arr[i] = Character.getNumericValue(str.charAt(i));
        }

        return arr;
    }
}
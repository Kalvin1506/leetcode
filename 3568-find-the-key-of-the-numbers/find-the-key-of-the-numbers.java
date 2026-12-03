class Solution {
    public int generateKey(int num1, int num2, int num3) {
        String fnum1 = String.format("%04d", num1);
        String fnum2 = String.format("%04d", num2);
        String fnum3 = String.format("%04d", num3);
        int len1 = fnum1.length();
        int len2 = fnum2.length();
        int len3 = fnum3.length();
        StringBuilder sb = new StringBuilder();
        StringBuilder res = new StringBuilder();
        for(int i =0;i<fnum1.length();i++){
            int one = Character.getNumericValue(fnum1.charAt(i));
            int two = Character.getNumericValue(fnum2.charAt(i));
            int thre = Character.getNumericValue(fnum3.charAt(i));
            int m = Math.min(one, Math.min(two,thre));
            sb.append(m);//7770
        }
        //res = sb.reverse();

        return Integer.parseInt(sb.toString());
    }
}
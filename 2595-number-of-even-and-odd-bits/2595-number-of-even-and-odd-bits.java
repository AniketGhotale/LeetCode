class Solution {
    public int[] evenOddBit(int n) {
        StringBuilder sb = new StringBuilder();
        while(n > 0){
            sb.append(n % 2);
            n/=2;
        }
        //sb = sb.reverse();
        int res[] = new int[2];
        for(int i=0; i<sb.length(); i++){
            if(i % 2 == 0 && sb.charAt(i) == '1'){
                res[0]++;
            }else if(i % 2 == 1 && sb.charAt(i) == '1'){
                res[1]++;
            }
        }
        return res;
    }
}
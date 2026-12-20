class Solution {
    public int binaryGap(int n) {
        int max = 0;
        StringBuilder sb = new StringBuilder();
        while(n > 0){
            sb.append(n%2);
            n/=2;
        }
        sb = sb.reverse();
        for(int i=0; i<sb.length(); i++){
            if(sb.charAt(i) == '1'){
                int res = 0;
                for(int j=i+1; j<sb.length(); j++){
                    if(sb.charAt(j) == '1'){
                        res++;
                        max = Math.max(max,res);
                        res = 0;
                        continue;
                    }else{
                        res++;
                    }
                }
            }
        }
        return max;
    }
}
class Solution {
    public int minChanges(int n, int k) {
        int res = 0;
        while(n > 0 || k > 0){
            if( (n&1) == 1 && (k&1) == 0){
                res++;
            }else if( (n&1) == (k&1) ){
                
            }else{
                return -1;
            }
            n = n>>1;
            k = k >> 1; 
        } 
        return res;
    }
}
class Solution {
    public int countMonobit(int n) {
        int res = 0;
        for(int i=0; i<=n; i++){
            boolean flag = true;
            int num = i;
            while(num > 1){
                if( (num&1) != ((num>>1)&1)){
                    flag = false;
                    break;
                }
                num = num>>1;
            }
            if(flag){
                res++;
            }
        }
        return res;
    }
}
class Solution {
    public int findComplement(int num) {
        int res = 0;
        int count = 1;
        StringBuilder sb = new StringBuilder();
        while(num > 0){
            if( (num & 1) == 0){
                res += count;
            }else{
                
            }
            count = count * 2;
            num = num >> 1;
        }
        return res;
    }

}
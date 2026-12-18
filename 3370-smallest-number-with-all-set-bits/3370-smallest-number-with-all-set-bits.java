class Solution {
    public int smallestNumber(int n) {
        for(int i=1; i<=10; i++){
            if(Math.pow(2,i) > n){
                return (int) Math.pow(2,i)-1;
            }
        }
        return -1;
        // int value = 0;

        // while (value < n) {
        //     value = (value << 1) | 1;
        // }

        // return value;
    }
}
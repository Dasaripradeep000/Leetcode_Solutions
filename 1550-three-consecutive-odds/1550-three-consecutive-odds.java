class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        boolean istrice = false;
        int current =0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] %2 !=0){
                current++;
                if(current ==3){
                    return true;
                }
            }
            else{
                current =0;
            }
        }
        return istrice;
    }
}
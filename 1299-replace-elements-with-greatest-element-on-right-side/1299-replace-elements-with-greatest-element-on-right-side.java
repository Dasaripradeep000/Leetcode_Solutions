class Solution {
    public int[] replaceElements(int[] arr) {
        int [] ans = new int[arr.length];
        for(int i=0; i< arr.length;i++){
            if(i!=arr.length-1){
                int max = Integer.MIN_VALUE;
                for(int j=i+1; j<arr.length; j++){
                    if(arr[j]>max){
                        max = arr[j];
                    }
                    ans[i] = max;
                }
            }
            else{
                ans[i]= -1;
            }
        }
        return ans;
    }
}

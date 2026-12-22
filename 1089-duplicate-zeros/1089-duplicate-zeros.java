class Solution {
    public void duplicateZeros(int[] arr) {
        ArrayList<Integer> mid = new ArrayList<>();
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == 0) {
                mid.add(0);
                mid.add(0);
            }
            else {
                mid.add(arr[i]);
            }
        }
        for(int i=0; i <arr.length; i++) {
            arr[i]=mid.get(i);
        }
    }
}

class Solution {
    public String[] assignUmbrella(int[] rain) {
        String[] arr = new String[rain.length];
        int alice = 0;
        int bob = 0;
        for (int i = 0; i < rain.length; i++) {
            if (rain[i] == 0) {
                arr[i] = "None";
            }
            else if (i <rain.length-1 && rain[i+1] == 1){
                if (alice <= bob) {
                    arr[i] = "Alice";
                    alice++;
                } 
                else {
                    arr[i] = "Bob";
                    bob++;
                }
            }
            else {
                arr[i] = "Bob";
                bob++;
            }
        }

        return arr;
    }
}

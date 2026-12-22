class Solution {
    public String reverseWords(String s) {
        String output = "";
        String output1[] = s.trim().split("\\s+");
        for (int i=output1.length-1; i>= 0;i--) {
            if (  i==0) {
                output = output+output1[i];
            } else {
                output = output+output1[i]+ " ";
            }
        }
        return output;
    }
}

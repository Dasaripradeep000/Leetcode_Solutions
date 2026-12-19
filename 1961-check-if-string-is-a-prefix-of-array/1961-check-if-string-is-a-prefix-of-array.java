class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String combine = "";
        for(int i=0; i<words.length; i++){
            combine += words[i];
            if(s.equals(combine)){
                return true;
            }
        }
        return false;
    }
}
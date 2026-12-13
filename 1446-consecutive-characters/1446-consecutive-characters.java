class Solution {
    public int maxPower(String s) {
        int max =0;
        int current=0;
        for(int i=0; i<s.length()-1; i++){
            if(s.charAt(i)==s.charAt(i+1)){
                current++;
                if(current > max){
                    max = current;
                }
            }
            else{
                current=0;
            }
            
        }
        return max+1;
        
    }
}
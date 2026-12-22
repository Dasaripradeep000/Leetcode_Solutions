class Solution {
    public int maxVowels(String s, int k) {
        int max=0;
        int count=0;
        //String a = "";

        for(int i=0; i<k; i++){
            //a += s.charAt(i);

            if(s.charAt(i) == 'a' || s.charAt(i)=='e' || s.charAt(i)== 'i' || s.charAt(i)== 'o' || s.charAt(i)== 'u'){
                count++;
            }
            if(count >  max){
                max = count;
            }

        }
        for(int i=k; i<s.length() ; i++){
            char add = s.charAt(i);
            if (add == 'a' || add == 'e' || add == 'i' || add == 'o' || add == 'u') {
                count++;
            }

            char rem = s.charAt(i - k);
            if (rem == 'a' || rem == 'e' || rem == 'i' || rem == 'o' || rem == 'u') {
                count--;
            }

            if (count > max) {
                max = count;
            }

        }
        return max;
    }
}
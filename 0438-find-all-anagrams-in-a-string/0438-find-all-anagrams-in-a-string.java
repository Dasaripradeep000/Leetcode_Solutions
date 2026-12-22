class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> anagram = new ArrayList<Integer>();
        int x = s.length();
        int y = p.length();
        if(y > x) {
            return anagram;
        }
        for(int i =0; i<=x-y; i++) {
            int[] freq1= new int[26];
            int[] freq2 = new int[26];
            for(int j =0; j <y; j++) {
                freq1[s.charAt(i+j)-'a']++;
                freq2[p.charAt(j)-'a']++;
            }
            if(Arrays.equals(freq1, freq2)) {
                anagram.add(i);
            }
        }
        return anagram;
    }
}

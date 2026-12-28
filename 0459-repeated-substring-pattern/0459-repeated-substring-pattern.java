class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String doubled = s+s;
        String simple = doubled.substring(1, doubled.length() - 1);
        return simple.contains(s);
    }
}
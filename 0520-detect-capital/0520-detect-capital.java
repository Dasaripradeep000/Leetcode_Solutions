class Solution {
    public boolean detectCapitalUse(String word) {
        int k = 0;
        for (int i = 0; i < word.length(); i++) {
            if (Character.isUpperCase(word.charAt(i))) {
                k++;
            }
        }
        return k== 0 ||
               k== word.length() ||
               k== 1 && Character.isUpperCase(word.charAt(0));
    }
}

class Solution {
    public boolean detectCapitalUse(String word) {
        int upperCount = 0;

        for (int i = 0; i < word.length(); i++) {
            int ascii = word.charAt(i);
            if (ascii >= 65 && ascii <= 90) {
                upperCount++;
            }
        }

        int firstAscii = word.charAt(0);
        boolean firstIsUpper = (firstAscii >= 65 && firstAscii <= 90);

        return upperCount == word.length()
            || upperCount == 0
            || (upperCount == 1 && firstIsUpper);
    }
}
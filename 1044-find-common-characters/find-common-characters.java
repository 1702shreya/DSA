class Solution {
    public List<String> commonChars(String[] words) {
        int[] minFreq = new int[26];
        String first = words[0];
        for (int i = 0; i < first.length(); i++) {
            minFreq[first.charAt(i) - 'a']++;
        }

        int[] currFreq = new int[26];
        for (int i = 1; i < words.length; i++) {
            Arrays.fill(currFreq, 0);
            String w = words[i];
            for (int j = 0; j < w.length(); j++) {
                currFreq[w.charAt(j) - 'a']++;
            }

            boolean anyCommon = false;
            for (int j = 0; j < 26; j++) {
                if (currFreq[j] < minFreq[j]) {
                    minFreq[j] = currFreq[j];
                }
                if (minFreq[j] > 0) {
                    anyCommon = true;
                }
            }

            if (!anyCommon) {
                return Collections.emptyList();
            }
        }

        List<String> result = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            if (minFreq[i] > 0) {
                String ch = String.valueOf((char) (i + 'a'));
                for (int k = 0; k < minFreq[i]; k++) {
                    result.add(ch);
                }
            }
        }
        return result;
    }
}
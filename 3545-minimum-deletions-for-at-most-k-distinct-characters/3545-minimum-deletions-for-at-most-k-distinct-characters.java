class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        java.util.Arrays.sort(freq);

        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        int remove = distinct - k;
        int ans = 0;

        for (int f : freq) {
            if (f > 0 && remove > 0) {
                ans += f;
                remove--;
            }
        }

        return ans;
    }

}
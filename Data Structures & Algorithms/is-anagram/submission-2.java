class Solution {
    public boolean isAnagram(String s, String t) {
        // Check the length first!
        if (s.length() != t.length()) {
            return false;
        }

        int freq[] = new int[26];

        // Count frequencies
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for(int c : freq){
            if(c!= 0){
                return false;
            }
        }
        return true;
    }

}

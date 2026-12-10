class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        if(s1.length() > s2.length()){
            return false;
        }

        for(int i = 0; i < s1.length(); i++){
            map1.put(s1.charAt(i), map1.getOrDefault(s1.charAt(i), 0) + 1);
        }

        for(int i = 0; i < s1.length(); i++){
            char ch = s2.charAt(i);
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        }

        if (map1.equals(map2)) {
            return true;
        }

        // Step 4: Slide the window
        int left = 0;

        for (int right = s1.length(); right < s2.length(); right++) {

            // Add new character
            char rightChar = s2.charAt(right);
            map2.put(rightChar, map2.getOrDefault(rightChar, 0) + 1);

            // Remove left character
            char leftChar = s2.charAt(left);

            map2.put(leftChar, map2.get(leftChar) - 1);

            // Remove character if frequency becomes zero
            if (map2.get(leftChar) == 0) {
                map2.remove(leftChar);
            }

            left++;

            // Compare frequencies
            if (map1.equals(map2)) {
                return true;
            }
        }

        return false;
    }
}
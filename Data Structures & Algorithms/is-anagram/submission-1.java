class Solution {
    public boolean isAnagram(String s, String t) {
        // Check the length first!
        if(s.length() != t.length()){
            return false;
        }

        char ch1[] = s.toCharArray();
        char ch2[] = t.toCharArray();
        
        Arrays.sort(ch1);
        Arrays.sort(ch2);

        int i = 0; 
        int j = 0;

        return Arrays.equals(ch1, ch2);

    }
}

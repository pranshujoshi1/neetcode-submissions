class Solution {
    public boolean hasDuplicate(int[] arr) {
        HashSet<Integer> set = new HashSet<>();

        for(int val : arr){
            if(!set.add(val)){
                return true;
            }
        }
        return false;
    }
}
class Solution {
    public boolean hasDuplicate(int[] arr) {
        int i = 0;
        int j = i + 1;

        while (i < arr.length && j < arr.length) {

            if (arr[i] == arr[j]) {
                return true;

            }if (j == arr.length - 1) {
                i++;
                j = i + 1;
            }
            else{
                j++;
            }
            
        }
        return  false;
    }
}
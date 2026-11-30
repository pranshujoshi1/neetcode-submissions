class Solution {
    public int[] productExceptSelf(int[] arr) {
        int result[] = new int[arr.length];
        result[0] = 1;

        for (int i = 1; i < arr.length; i++) {
            result[i] = result[i - 1] * arr[i - 1];
        }

        int right = 1;
        for (int i = arr.length - 1; i >= 0; i--) {
            result[i] = result[i] * right;
            right = right * arr[i];
        }

        return result;
    }
}

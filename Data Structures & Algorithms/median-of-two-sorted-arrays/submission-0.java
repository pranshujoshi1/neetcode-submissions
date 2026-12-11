class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Merge both the arrays
        int arr[] = new int[nums1.length + nums2.length];
        int i = 0, j = 0, k = 0;

        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] <= nums2[j]) {
                arr[k++] = nums1[i++];
            } else {
                arr[k++] = nums2[j++];
            }
        }
        //remaining elements from nums1
        while (i < nums1.length) {
            arr[k++] = nums1[i++];
        }

        //remaining elements from nums2
        while (j < nums2.length) {
            arr[k++] = nums2[j++];
        }

        int n = arr.length;
        int mid = n / 2;

        if (n % 2 == 0) {
            return (arr[mid - 1] + arr[mid]) / 2.0;
        }
        return arr[mid];
    }
}
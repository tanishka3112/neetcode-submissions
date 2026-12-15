class Solution {
    public int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) return -1;
        
        int n = nums.length;
        int peakIdx = findPeak(nums);
        
        // Target lies in the left sorted subarray [0 ... peakIdx]
        if (target >= nums[0] && target <= nums[peakIdx]) {
            return binarySearch(nums, 0, peakIdx, target);
        }
        
        // Target lies in the right sorted subarray [peakIdx + 1 ... n - 1]
        return binarySearch(nums, peakIdx + 1, n - 1, target);
    }
    
    private int findPeak(int[] nums) {
        int low = 0, high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] > nums[high]) {
                // Peak must be to the right of mid
                low = mid + 1;
            } else {
                // Peak is at mid or to the left
                high = mid;
            }
        }
        // Returns index of minimum element; peak is (low - 1 + n) % n
        return (low == 0) ? nums.length - 1 : low - 1;
    }
    
    private int binarySearch(int[] nums, int start, int end, int target) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) start = mid + 1;
            else end = mid - 1;
        }
        return -1; // Target not found
    }
}

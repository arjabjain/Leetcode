class Solution {

    // Returns index of the largest element (pivot), or -1 if array is not rotated
    static int pivot(int[] nums) {
        int s = 0;
        int e = nums.length - 1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (mid < e && nums[mid] > nums[mid + 1]) {
                return mid;
            }
            if (mid > s && nums[mid] < nums[mid - 1]) {
                return mid - 1;
            }

            if (nums[mid] <= nums[s]) {
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }

        return -1;
    }

    static int binarysearch(int[] nums, int s, int e, int target) {
        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (target > nums[mid]) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }

        return -1;
    }

    public int search(int[] nums, int target) {
        int n = nums.length;
        int pivotIndex = pivot(nums);

        // If not rotated, do a normal binary search on the whole array
        if (pivotIndex == -1) {
            return binarysearch(nums, 0, n - 1, target);
        }

        if (nums[pivotIndex] == target) {
            return pivotIndex;
        }

        if (target >= nums[0]) {
            return binarysearch(nums, 0, pivotIndex - 1, target);
        }

        return binarysearch(nums, pivotIndex + 1, n - 1, target);
    }
}
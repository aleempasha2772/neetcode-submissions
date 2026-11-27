class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
    int right = numbers.length - 1;

    while (left < right) {
        int sum = numbers[left] + numbers[right];

        if (sum == target) {
            // Return 1-based indices as required by the problem
            return new int[]{left + 1, right + 1};
        } else if (sum < target) {
            // Move the left pointer to increase the sum
            left++;
        } else {
            // Move the right pointer to decrease the sum
            right--;
        }
    }

    // If no solution is found, return an empty array or throw an exception
    return new int[]{-1, -1}; // Indicate no solution
    }
}

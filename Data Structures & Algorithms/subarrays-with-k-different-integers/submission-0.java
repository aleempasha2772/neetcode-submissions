class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {

        return atMostK(nums, k) - atMostK(nums, k - 1);
    }

    private int atMostK(int[] nums, int k) {

        if (k < 0) {
            return 0;
        }

        int left = 0;
        int count = 0;

        Map<Integer, Integer> map = new HashMap<>();

        for (int right = 0; right < nums.length; right++) {

            // 1. Add the current element
            int current = nums[right];

            map.put(current, map.getOrDefault(current, 0) + 1);

            // 2. Shrink window if distinct count exceeds k
            while (map.size() > k) {

                int leftElement = nums[left];

                map.put(leftElement, map.get(leftElement) - 1);

                if (map.get(leftElement) == 0) {
                    map.remove(leftElement);
                }

                left++;
            }

            // 3. Count valid subarrays ending at right
            count += right - left + 1;
        }

        return count;
    }
    
}
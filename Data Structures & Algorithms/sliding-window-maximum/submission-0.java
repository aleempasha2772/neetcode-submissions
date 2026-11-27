class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int numWindows = n - k + 1;
        int[] arr = new int[numWindows];
        
        for(int i=0;i<numWindows;i++) {
        	List<Integer> list = new ArrayList<>();
        	for(int j = i;j< i + k;j++) {
        		list.add(nums[j]);
        	}
        	arr[i] = Collections.max(list);
        }
        return arr;
    }
}

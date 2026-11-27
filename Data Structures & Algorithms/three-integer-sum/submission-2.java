class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        Set<List<Integer>> set = new HashSet<>();
        
        for(int i=0;i<n;i++) {
        	int left = i+1;
        	int right = n-1;
        	while(left < right) {
        		int sum = nums[i]+nums[left]+nums[right];
        		if(sum > 0) {
        			right--;
        		}else if(sum<0) {
        			left++;
        		}else {
        			set.add(Arrays.asList(nums[i],nums[left],nums[right]));
        			left++;
        			right--;
        		}
        	}
        	
        }
        
        return new ArrayList<>(set);
    }
}

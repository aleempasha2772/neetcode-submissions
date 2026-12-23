class Solution {
    public int subarraySum(int[] nums, int k) {
        if(nums.length == 0) {
			return 0;
		}
		
		Map<Integer,Integer> map = new HashMap<>();
		int result =0;
		int currSum = 0;
		
		for(int i=0;i< nums.length; i++) {
			currSum += nums[i];
			if (currSum == k) {
			    result++;
			}
			
			if(map.containsKey(currSum-k)) {
				result += map.get(currSum-k);
			}
			
			map.put(currSum, map.getOrDefault(currSum, 0)+1);
		}
		
		return result;
    }
}
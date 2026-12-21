class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        int result = 0;
        int currentSum = 0;
        for(int i=0;i<nums.length;i++){
            currentSum = currentSum+nums[i];
            if(currentSum == k){
                result++;
            }
            if(map.containsKey(currentSum-k)){
                result = result+ map.get(currentSum-k);
            }
            map.put(currentSum,map.getOrDefault(currentSum,0)+1);
        }
        return result;
    }
}
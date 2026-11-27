class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();

    
        int[] arr = new int[k];
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        int[] result = map.entrySet()
                 .stream()
                 .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()) 
                 .limit(k) // sort by value descending
                 .mapToInt(Map.Entry::getKey)  // extract the key as int
                 .toArray();                   // collect into int[]

        System.out.println(map);
        return result;
    }
}

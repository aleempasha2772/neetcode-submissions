// class Solution {
//     public int[] topKFrequent(int[] nums, int k) {
//         Map<Integer,Integer> map = new HashMap<>();

    
//         int[] arr = new int[k];
//         for(int i=0;i<nums.length;i++){
//             map.put(nums[i],map.getOrDefault(nums[i],0)+1);
//         }
//         int[] result = map.entrySet()
//                  .stream()
//                  .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()) 
//                  .limit(k) // sort by value descending
//                  .mapToInt(Map.Entry::getKey)  // extract the key as int
//                  .toArray();                   // collect into int[]
//         System.out.println(map);
//         return result;
//     }
// }
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        List<Integer>[] list = new List[nums.length +1];

        for(int n : nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }

        for(int num: map.keySet()){
            int freq = map.get(num);
            if(list[freq] == null){
                list[freq] = new ArrayList<>();
            }

            list[freq].add(num);
        }

        int[] result = new int[k];
	    int counter = 0;
	    for (int freq = nums.length; freq >= 1 && counter < k; freq--) {
	        if (list[freq] != null) {
	            for (int num : list[freq]) {
	                result[counter++] = num;
	                if (counter == k) break;
	            }
	        }
	    }


        return result;
    }
}

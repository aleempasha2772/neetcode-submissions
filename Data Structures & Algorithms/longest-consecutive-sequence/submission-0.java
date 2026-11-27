class Solution {
    public int longestConsecutive(int[] nums) {
        int longestLength = 0;
        Map<Integer,Boolean> map = new HashMap<>();
        for(int num:nums){
            map.put(num,Boolean.FALSE);
        }

        for(int num:nums){
            int currentLength = 1;
            int nextNumber = num +1;
            while(map.containsKey(nextNumber) && map.get(nextNumber) == false){
                currentLength++;
                map.put(nextNumber,Boolean.TRUE);
                nextNumber++;
            }

            int previousNumber = num -1;
            while(map.containsKey(previousNumber) && !map.get(previousNumber)){
                currentLength++;
                map.put(previousNumber,Boolean.TRUE);
                previousNumber--;
            }
            longestLength = Math.max(longestLength,currentLength);
        }

        

        return longestLength;
    }
}

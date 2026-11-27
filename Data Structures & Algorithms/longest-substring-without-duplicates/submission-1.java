class Solution {
    public int lengthOfLongestSubstring(String s) {

       if(s == null || s.length() ==0){
        return 0;
       }

       int i=0;
       int maxLenght = 0;
       Map<Character,Integer> map = new HashMap<>();

       for(int j=0;j<s.length();j++){
        Character currentChar = s.charAt(j);

        if(map.containsKey(currentChar) && map.get(currentChar)+1 >= i){
            i = map.get(currentChar)+1;
        }

        map.put(currentChar,j);
        maxLenght = Math.max(maxLenght, j-i +1);
       }

       return maxLenght;
    }
}

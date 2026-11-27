class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList); // ← O(1) lookup
        if (!wordSet.contains(endWord)) return 0; 
        Queue<String> queue = new LinkedList<>();
        queue.add(beginWord);
        queue.add(null);

        Set<String> nodesVisited = new HashSet<>();
        nodesVisited.add(beginWord);
        int level = 1;
        while(!queue.isEmpty()){
            String word = queue.poll();
            if(word == null){
                level++;
                if(!queue.isEmpty()){
                   queue.add(null); 
                }
                continue;
            }

            if(word.equals(endWord)){
                return level;
            }

            for(int i=0;i<word.length();i++){
                char[] chars = word.toCharArray();
                for(char c = 'a'; c <= 'z';c++){
                    if(c == word.charAt(i)) continue; 
                    chars[i] = c;
                    String nextWord = new String(chars);
                    if(wordSet.contains(nextWord) && !nodesVisited.contains(nextWord)){
                        nodesVisited.add(nextWord);
                        queue.offer(nextWord);
                    }

                }
            }
        }

        return 0;
    }
}
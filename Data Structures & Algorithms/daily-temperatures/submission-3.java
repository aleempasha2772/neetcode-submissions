class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        if(n == 0 ){
            return null;
        }
        Stack<Integer> stack = new Stack<>();
        int[] arr = new int[n];

        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && temperatures[i] >= temperatures[stack.peek()]){
                stack.pop();
            }

            if(!stack.isEmpty()){
                arr[i] = stack.peek() - i;
            }

            stack.push(i);
        }

        return arr;
    }
}

class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stk = new Stack<>();
        int n = heights.length;
        int[] pse = new int[n];
        int[] nse = new int[n];
        for(int i = n - 1;i >= 0;i--){
            while(!stk.isEmpty() && heights[stk.peek()] >= heights[i]){
                stk.pop();
            }
            if(stk.isEmpty()) nse[i] = n;
            else nse[i] = stk.peek();
            stk.push(i);
        }
        stk = new Stack<>();
        for(int i = 0;i < n;i++){
            while(!stk.isEmpty() && heights[i] <= heights[stk.peek()]){
                stk.pop();
            }
            if(stk.isEmpty()) pse[i] = -1;
            else pse[i] = stk.peek();
            stk.push(i);
        }
        int max = 0;
        for(int i = 0;i < n;i++){
            int area = heights[i] * (nse[i] - pse[i] - 1);
            max = Math.max(max,area);
        }
        return max;
    }
}
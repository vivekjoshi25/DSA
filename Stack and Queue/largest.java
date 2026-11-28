class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxarea=0;
        int n=heights.length;
        Stack<Integer> st=new Stack<>();
        for(int i=0; i<=n; i++){
            int curr= (i==n) ?1 :heights[i];
            while(!st.isEmpty() && heights[st.peek()]>=curr){
                int height=heights[st.pop()];
                int nse=i;
                int pse= st.isEmpty() ? -1:st.peek();
                int area= height * (nse-pse-1);
                maxarea=Math.max(area,maxarea);
            }
            st.push(i);
        }
        return maxarea;
    }
}
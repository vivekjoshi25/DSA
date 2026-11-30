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

    public int maximalRectangle(char[][] matrix) {
        int row=matrix.length;
        int col=matrix[0].length;
        if(matrix.length==0){
            return 0;
        }
        int[] heights =new int[col];
        int maxarea=0;
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                if(matrix[i][j]=='1'){
                    heights[j]++;
                }
                else{
                    heights[j]=0;
                }
            }
            maxarea=Math.max(maxarea,largestRectangleArea(heights));
        }
        return maxarea;

    }
}
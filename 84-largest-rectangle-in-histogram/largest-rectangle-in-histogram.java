class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> s=new Stack<>();
        int mh=0;
        for(int i=0;i<=heights.length;i++){
            int ch=(i==heights.length)? 0:heights[i];
            while(!s.isEmpty()&& heights[s.peek()]>ch){
                        int h=heights[s.pop()];
                        int w;
                        if(s.isEmpty()) w=i;
                        else{
                            w=i-s.peek()-1;
                        }
                        int a=w*h;
                        mh=Math.max(mh,a);
            }
            s.push(i);
        }
        return mh;
    }
}
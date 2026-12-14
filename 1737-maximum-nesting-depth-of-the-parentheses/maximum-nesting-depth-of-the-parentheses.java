class Solution {
    public int maxDepth(String s) {
        int d=0;
        int md=0;
        for(char i:s.toCharArray()){
            if(i=='('){
                d++;
                md=Math.max(d,md);
            }
            else if(i==')') d--;
        }
        return md;
    }
}
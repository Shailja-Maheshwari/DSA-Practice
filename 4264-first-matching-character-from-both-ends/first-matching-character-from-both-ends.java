class Solution {
    public int firstMatchingIndex(String s) {
        int r=0;
        int l=s.length()-1;
        while(r<=l){
            if(s.charAt(r)==s.charAt(l)) return r;
            r++;
            l--;
        }
        return -1;
    }
}
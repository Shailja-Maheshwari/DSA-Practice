class Solution {
    public String makeGood(String s) {
        Stack<Character> st=new Stack<>();
         
        for(char c:s.toCharArray()){
            if(!st.isEmpty() && Character.toLowerCase(st.peek())==Character.toLowerCase(c)&& c!=st.peek()) st.pop();
            else   st.push(c);
        }
        StringBuilder ans=new StringBuilder();
        for(char i:st){
            ans.append(i);
        }
        return ans.toString();
    }
}
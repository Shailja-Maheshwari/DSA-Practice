class Solution {
    public String simplifyPath(String path) {
      Stack<String> s=new Stack<>();
      String[] p=path.split("/");
      for(String i:p){
        if(i.equals("") || i.equals(".")) continue;
        else if(i.equals("..")){
            if(!s.isEmpty()) s.pop();
        }
        else s.push(i);
      }
      StringBuilder ans=new StringBuilder();
      for(String i:s){
        ans.append("/").append(i);
      }
      return ans.length()==0?"/":ans.toString();
    }
}
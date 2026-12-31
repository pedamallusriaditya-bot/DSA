class Solution {
    public String doIt(String n,int len,int index){
        if(n.length()==2*len){
            return n;
        }
        return doIt(n+(char) ('a' + (n.charAt(index) - 'a' + 1) % 26),len,index+1);
    }
    public char kthCharacter(int k) {
        Solution s=new Solution();
        String ans="a";
        while(ans.length()<k){
           ans=s.doIt(ans,ans.length(),0);
        }
        return ans.charAt(k-1);
    }
}
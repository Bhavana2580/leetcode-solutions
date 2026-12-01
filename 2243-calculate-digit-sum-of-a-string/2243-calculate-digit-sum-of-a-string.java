class Solution {
    public String digitSum(String s, int k) {
        while(s.length()>k){
            String ans="";
            for(int i=0;i<s.length();i=i+k){
                int sum=0;
                int end=Math.min(i+k,s.length());
                for(int j=i;j<end;j++){
                    sum+=s.charAt(j)-'0';
                }
                ans+=sum;
            }
            s=ans;
        }
        return s;
    }
}
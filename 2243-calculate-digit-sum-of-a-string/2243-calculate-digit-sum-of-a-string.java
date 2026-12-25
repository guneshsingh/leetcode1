class Solution {
    public String digitSum(String s, int k) {
        int len=s.length();
        
        
        while(s.length()>k){
            String ans="";
        for(int i=0;i<s.length();i=i+k){
            int n=0;
            for (int j = i; j < i + k && j < s.length(); j++) {
                    n += s.charAt(j) - '0';
                }
            ans+=String.valueOf(n);
            
        }
        s=ans;}
        return s;
    }
}
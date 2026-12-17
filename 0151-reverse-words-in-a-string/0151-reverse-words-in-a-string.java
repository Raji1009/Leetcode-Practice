class Solution {
    public String reverseWords(String s) {
        int idx=s.length()-1;
        int start,end;
        StringBuilder res=new StringBuilder();
        
        while(idx>=0){
            while(idx>=0 && s.charAt(idx)==' '){
                idx--;
            }

            end=idx;

            while(idx>=0 && s.charAt(idx)!=' '){
                idx--;
            }

            start=idx+1;

            String curr=s.substring(start,end+1);
            res.append(curr);
            res.append(" ");
        }

        return res.toString().trim();
    }
}
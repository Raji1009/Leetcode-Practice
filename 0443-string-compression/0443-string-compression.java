class Solution {
    public int compress(char[] chars) {
        int i=0;
        int j=0;
        int count;
        int n=chars.length;

        while(j<n){
            char curr=chars[j];
            count=0;

            while(j<n && chars[j]==curr){
                j++;
                count++;
            }

            chars[i++]=curr;

            if(count>1){
                String s=Integer.toString(count);
                for(char c:s.toCharArray()){
                    chars[i++]=c;
                }
            }
        }
        return i;
    }

}
class Solution {
    public String removeOccurrences(String s, String part) {
        StringBuilder st=new StringBuilder();
        int m=part.length();
        for(char c : s.toCharArray()){
            st.append(c);
            while(st.length()>=m && st.substring(st.length()-m).equals(part)){
                st.delete(st.length()-m,st.length());
            }
        }
        return st.toString();
    }
}
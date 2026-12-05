class Solution {
    public String resultingString(String s) {

        StringBuilder st = new StringBuilder();

        for(char c : s.toCharArray()){
            int length = st.length();

            if(length>0){
                char top = st.charAt(length-1);
                if(helper(top,c)){
                    st.deleteCharAt(length-1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();

    }

    private boolean helper(char a, char b){
        int diffrence = Math.abs(a-b);

        return diffrence==1 || diffrence ==25;
    }
}
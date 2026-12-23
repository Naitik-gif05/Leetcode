class Solution {
    public int longestValidParentheses(String s) {
        Deque<Integer> st = new ArrayDeque<>();
        st.push(-1);
        int maxLen = 0;

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch =='('){
                st.push(i);
            }
            else{
                //pop
                st.pop();
                //agar jo pop hua h , vo ek opening bracket ka index nahi tha , toh pkka stack empty hogya hoga
                if(st.isEmpty()){
                    //invalid case
                    //reset krdo
                    //left string part ko neglect karo and new left boundary set krdo aage badho
                    st.push(i);
                }
                else{
                    //valid case
                    int currLen = i - st.peek();
                    maxLen = Math.max(maxLen, currLen);
                }
            }
        }

        return maxLen;
    }
}
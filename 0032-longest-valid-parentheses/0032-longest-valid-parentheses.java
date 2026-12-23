class Solution {
    public int longestValidParentheses(String s) {
        
        int open = 0;
        int close = 0;
        int maxLen = 0;

        //case: 1
        //traveling left to right

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch =='('){
                open++;
            }
            else{
                close++;
            }
            //check for invalid or invalid clse
            if(close>open){
                //invalid 
                //reset
                open = 0;
                close = 0;    
            }
            else if(open == close){
                //valid
                maxLen = Math.max(maxLen , 2*close);
            }
        }

        //case: 2 
        //travelling right to left

        open = 0;
        close = 0;

        for(int i=s.length()-1; i>=0; i--){
            char ch = s.charAt(i);
            if(ch =='('){
                open++;
            }
            else{
                close++;
            }
            if(open>close){
                //invalid
                //reset
                open = 0;
                close = 0;
            }
            else if(open == close){
                //valid
                maxLen = Math.max(maxLen, 2*open);
            }
        }
        return maxLen;



        //space complexity O(n) by using stack

        // Deque<Integer> st = new ArrayDeque<>();
        // st.push(-1);
        // int maxLen = 0;

        // for(int i=0; i<s.length(); i++){
        //     char ch = s.charAt(i);
        //     if(ch =='('){
        //         st.push(i);
        //     }
        //     else{
        //         //pop
        //         st.pop();
        //         //agar jo pop hua h , vo ek opening bracket ka index nahi tha , toh pkka stack empty hogya hoga
        //         if(st.isEmpty()){
        //             //invalid case
        //             //reset krdo
        //             //left string part ko neglect karo and new left boundary set krdo aage badho
        //             st.push(i);
        //         }
        //         else{
        //             //valid case
        //             int currLen = i - st.peek();
        //             maxLen = Math.max(maxLen, currLen);
        //         }
        //     }
        // }

        // return maxLen;
    }
}
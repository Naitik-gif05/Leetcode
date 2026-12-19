class Solution {
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(char ch: s.toCharArray()){
            //if this is a open bracket
            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            }
            else{
                //if ch is a closinf bracket
                //we are going to check stack ka top 
                //but best practice is to check first whether stack is empty or not
                if(st.isEmpty()){
                    return false;
                }
                if(ch ==')' && st.peek() != '('){
                    //no match
                    return false;
                }
                else if(ch == ']' && st.peek() != '['){
                    //no match
                    return false;
                }
                else if(ch == '}' && st.peek() != '{'){
                    //no match 
                    return false;
                }
                else{
                    //match -> cancel out -> stack ko pop karo
                    st.pop();
                }
            }
        }
        //if stack is empty, then iska mtlb valid expression tha
        if(st.isEmpty()){
            return true;
        }
        else{
            return false;
        }
    }
}
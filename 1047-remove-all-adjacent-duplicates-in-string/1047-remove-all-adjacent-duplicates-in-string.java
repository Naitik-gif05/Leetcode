class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(char ch: s.toCharArray()){
            if(!st.isEmpty()){
                if(st.peek() == ch){
                    st.pop();
                    //remove duplicates
                }
                else{
                    st.push(ch);
                    //not equal
                }
            }
            else{
                //stack is empty
                st.push(ch);
            }
        }

        //stack agar empty h toh return empty string as answer or
        //non empty h toh create a string using stack elements 
        //and reverse and return it as an answer

        StringBuilder str = new StringBuilder();

        while(!st.isEmpty()){
            str.append(st.peek());
            st.pop();
        }
        return str.reverse().toString();
    }
}
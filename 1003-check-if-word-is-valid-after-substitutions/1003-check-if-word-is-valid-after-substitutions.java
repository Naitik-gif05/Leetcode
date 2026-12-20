class Solution {
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(char ch: s.toCharArray()){
            if(ch =='a' || ch =='b'){
                st.push(ch);
            }
            else{
                //ch == 'c'
                //i want to check top 2 element of stack
                if(st.size()<2){
                    return false;
                }
                //first top should be 'b'
                if(st.peek() != 'b'){
                    return false;
                }
                //if ch=='b'
                st.pop();
                //second top should be a
                if(st.peek() != 'a'){
                    return false;
                }
                //if ch=='a'
                st.pop();
            }

        }
        if(st.isEmpty()){
            return true;
        }
        else{
            return false;
        }
    }
}
class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        int additions = 0;

        for(char ch: s.toCharArray()){
            if(ch =='('){
                st.push(ch);
            }
            else{
                //ch==')'
                //toh mujhe is closing bracket k liye stack me se ek opening brackest ko cancle out krna hoga
                if(st.isEmpty()){
                    additions++;

                }
                else{
                    //opening bracket present h stack me 
                    st.pop();
                }
            }
        }
        //final answer kis kis se banega -> addition , st.size()
        //additions -> number of opening brackets needed
        //number of closn=ing bracets needed
        int finalAns = additions + st.size();
        return finalAns;
    }
}
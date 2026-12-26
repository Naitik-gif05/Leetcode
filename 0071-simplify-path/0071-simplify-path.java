class Solution {
    public String simplifyPath(String path) {
        Deque<String> st = new ArrayDeque<>();

        String[] parts = path.split("/");
        for(String part : parts){
            if(part.isEmpty()){
                //ignore
                continue;
            }
            if(part.equals(".")){
                //ignore
                continue;
            }
            if(part.equals("..") && st.isEmpty()){
                continue;
            }
            if(part.equals("..") && !st.isEmpty()){
                st.pop();
            }
            else{
                st.push(part);
            }
        }

        if(st.isEmpty()){
            //iska matlab main root directory pr hu
            return "/";
        }
        else{
            //agar stack empty nahi h, toh answer build karlo StringBulider me
            StringBuilder str = new StringBuilder();

            while(!st.isEmpty()){
                str.append("/");
                str.append(st.removeLast());
                 
             
            }

            return str.toString();
        }
    }
}
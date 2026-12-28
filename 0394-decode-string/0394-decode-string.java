class Solution {
    public String decodeString(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();

        int number = 0;
        StringBuilder curr = new StringBuilder();

        for(char ch : s.toCharArray()){
            //case 1
            if(Character.isDigit(ch)){
                number = number*10 +(ch-'0');
            }
            else if(ch == '['){
                //case 2
                countStack.push(number);
                stringStack.push(curr);
                number = 0;
                curr = new StringBuilder();
            }
            else if(ch == ']'){
                //case 3
                int repeatCount = countStack.pop();
                StringBuilder prev = stringStack.pop();
                //ab hum prev me repeatCount times append krne wale hai

                for(int i=0; i<repeatCount; i++){
                    prev.append(curr);
                }
                curr = prev;
        

            }
            else{
                //case 4-> ch->alphabet string
                curr.append(ch);

            }
        }
        return curr.toString();
    }
}
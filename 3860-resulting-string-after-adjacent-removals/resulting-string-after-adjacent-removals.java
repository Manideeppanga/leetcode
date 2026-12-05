class Solution {
    public String resultingString(String s) {
        Stack<Character> stk = new Stack<>();
        for(int i = 0;i < s.length();i++){
            if(stk.isEmpty()){
                stk.push(s.charAt(i));
            }
            else{
                int n1 = (s.charAt(i) - 'a') % 26;
                int n2 = (stk.peek() - 'a') % 26;
                if(Math.abs(n1 - n2) == 1 || Math.abs(n1 - n2) == 25){
                    stk.pop();
                }
                else{
                    stk.push(s.charAt(i));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!stk.isEmpty()){
            sb.append(stk.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}
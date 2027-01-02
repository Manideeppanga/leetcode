class Solution {
    public int secondHighest(String s) {
        int  max = -1,smax = -1;
        // Set<Character> set = new HashSet<>();
        // for(char ch :s.toCharArray()){
        //     set.add(ch);
        // }
        for(int i = 0;i < s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(num > max){
                    smax = max;
                    max = num;
                }
                else if(num > smax && num < max){
                    smax = num;
                }
            }
        }
        return smax;
    }
}
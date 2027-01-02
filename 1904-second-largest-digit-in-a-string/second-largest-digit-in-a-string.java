class Solution {
    public int secondHighest(String s) {
        int  max = -1,smax = -1;
        Set<Character> set = new HashSet<>();
        for(char ch :s.toCharArray()){
            set.add(ch);
        }
        for(char ch : set){
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(num > max){
                    smax = max;
                    max = num;
                }
                else if(num > smax){
                    smax = num;
                }
            }
        }
        return smax;
    }
}
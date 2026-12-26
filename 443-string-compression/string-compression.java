class Solution {
    public int compress(char[] chars) {
        int idx = 0;
        int n = chars.length;
        for(int i = 0;i < n;i++){
            char ch = chars[i];
            int count = 0;
            while(i < n && ch == chars[i]){
                count++;
                i++;
            }
            if(count == 1) chars[idx++] = ch;
            else{
                chars[idx++] = ch;
                String st = String.valueOf(count);
                for(char d : st.toCharArray()){
                    chars[idx++] = d;
                }
            }
            i--;
        }
        return idx;
    }
}
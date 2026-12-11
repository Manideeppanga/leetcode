class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character , String> mp = new HashMap<>();
        String[] words = s.split(" ");
        if(pattern.length() != words.length){
            return false;
        }
        for(int i = 0;i < words.length;i++){
            if(mp.containsKey(pattern.charAt(i))){
                if(!mp.get(pattern.charAt(i)).equals(words[i])){
                    return false;
                }
            }
            else {
                if(mp.containsValue(words[i])){
                    return false;
                }
            }
            mp.put(pattern.charAt(i),words[i]);
        }
        return true;
    }
}
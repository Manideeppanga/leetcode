class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new HashSet<>();
        for(int i : bulbs){
            if(set.contains(i)){
                set.remove(i);
            }
            else{
                set.add(i);
            }
        }
        List<Integer> lst = new ArrayList<>();
        lst.addAll(set);
        Collections.sort(lst);
        return lst;
    }
}
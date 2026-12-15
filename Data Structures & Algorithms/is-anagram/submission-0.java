class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> countMap = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++){
            char charS = s.charAt(i);
            countMap.put(charS,countMap.getOrDefault(charS,0)+1);
        }
        for(int j = 0; j < t.length(); j++){
            char charT = t.charAt(j);
            if(!countMap.containsKey(charT)){
                return false;
            }
            countMap.put(charT,countMap.get(charT)-1);
            if(countMap.get(charT)==0){
                countMap.remove(charT);
            }
        }
        return countMap.isEmpty();
    }
}

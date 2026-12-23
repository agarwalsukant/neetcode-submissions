class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length())
            return false;

        Map<Character, Integer> map = new HashMap<>();
        
        for(int i=0;i<s.length();i++){

            if(map.containsKey(s.charAt(i))){
                int val = map.get(s.charAt(i));
                map.put(s.charAt(i), val+1);
            }
            else{
                map.put(s.charAt(i),1);
            }

             if(map.containsKey(t.charAt(i))){
                int val = map.get(t.charAt(i));
                map.put(t.charAt(i), val-1);
            }
            else{
                map.put(t.charAt(i),-1);
            }

        }

        for(Map.Entry<Character, Integer> keySet: map.entrySet()){
            if(keySet.getValue() !=0 )
            return false;
        }

        return true;

    }
}

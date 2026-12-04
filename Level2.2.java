class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> ans=new ArrayList<>();
        Map<Character,Character> map1=new HashMap<>();
         Map<Character,Character> map2=new HashMap<>();

        for(String word:words){
            boolean f=true;
            for(int i=0;i<word.length();i++){
            if((map1.containsKey(word.charAt(i))&&map1.get(word.charAt(i))!=pattern.charAt(i))||map2.containsKey(pattern.charAt(i))&&map2.get(pattern.charAt(i))!=word.charAt(i)){
                f=false;
                break;
            }

            map1.put(word.charAt(i),pattern.charAt(i));
            map2.put(pattern.charAt(i),word.charAt(i));
            
            }

            if(f)ans.add(word);
            map1.clear();
            map2.clear();
        }


        return ans;
    }
}

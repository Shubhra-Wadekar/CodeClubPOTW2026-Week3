class Solution {
    public int countCharacters(String[] words, String chars) {
        
        int[] c=new int[26];
        for(int i=0;i<chars.length();i++){
            int idx=chars.charAt(i)-'a';
            c[idx]++;
        }
        
        int total=0;
        for(String word:words){
            if(isGood(word,c))total+=word.length();

        }

        return total;
    }

   private boolean isGood(String word,int[] c){
    int[] ch=c.clone();
      for(int i=0;i<word.length();i++){
         int idx=word.charAt(i)-'a';
         if(ch[idx]==0)return false;
         ch[idx]--;
      }

      return true;
   }
}

class Solution {
    public int minSteps(String s, String t) {
      int changes=0;
       int[] c=new int[26];
        for(int i=0;i<t.length();i++){
            int idx=s.charAt(i)-'a';
            c[idx]++;
        }
    
      for(int i=0;i<s.length();i++){
         int idx=t.charAt(i)-'a';
         if(c[idx]==0)changes++;
         else c[idx]--;
      }

      return changes;
    }
}

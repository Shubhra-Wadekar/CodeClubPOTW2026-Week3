class Solution {
    public int lengthOfLastWord(String s) {
        int count=0;
        boolean c=false;
        for(int i=s.length()-1;i>=0;i--){
            if(c==false){
            if(s.charAt(i)!=' '){
                c=true;
                count++;
            }   
        }

        else{
           if(s.charAt(i)!=' '){
                
                count++;
            } 
            else return count;
        }
        }

        return count;
    }
}

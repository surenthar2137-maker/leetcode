class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        char[] rn = ransomNote.toCharArray();
         char[] mg = magazine.toCharArray();
         int num=rn.length;
         int count =0;
         for(int i=0;i<rn.length;i++) {
            char ch = rn[i];
            for(int j=0;j<mg.length;j++) {
                if(mg[j]==ch) {
                    count++;
                    mg[j] = '0';
                    break;
                }

            }
         }

      if(count==num) return true;
      else return false;
    }
}
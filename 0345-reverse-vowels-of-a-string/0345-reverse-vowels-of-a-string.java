class Solution {
    public String reverseVowels(String s) {
       StringBuilder sb = new StringBuilder();
       String str ="";
       int c=0;
      for(int i=0;i<s.length();i++) {
        String ch = s.charAt(i)+"";
        if(ch.equals("A")||ch.equals("E")||ch.equals("I")||ch.equals("O")||ch.equals("U")||ch.equals("a")||ch.equals("e")||ch.equals("i")||ch.equals("o")||ch.equals("u") ){
             sb.append(ch);
        }
      }
      char[] charArray = sb.toString().toCharArray();
      int left = 0;
      int right = charArray.length-1;
      while(left<right) {
        char temp = charArray[right];
        charArray[right] = charArray[left];
        charArray[left] = temp;
        left++;
        right--;
      }   
      for(int i=0;i<s.length();i++) {
        String ch = s.charAt(i)+"";
        if(ch.equals("A")||ch.equals("E")||ch.equals("I")||ch.equals("O")||ch.equals("U")||ch.equals("a")||ch.equals("e")||ch.equals("i")||ch.equals("o")||ch.equals("u") ){
              str+=charArray[c];
              c++;
        } else str+=ch;

        }
        return str;

      
    }
}
class Solution {
    public boolean rotateString(String s, String goal) {
        char[] ch1=s.toCharArray();
        char[] ch2=goal.toCharArray();
        int count =0;
        if(ch1.length==ch2.length){
        for(int i=0;i<ch1.length;i++){
            count =0;
            char c = ch1[0];
            for(int j=0;j<ch1.length-1;j++){
                ch1[j] = ch1[j+1];
            }
            ch1[ch1.length-1] = c;
            for(int k=0;k<ch1.length;k++){
                if(ch1[k]==ch2[k]){
                    count++;
                }
            }
            if(count==ch1.length) return true;

        } }
        return false;
    }
}
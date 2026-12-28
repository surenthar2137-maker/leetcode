class Solution {
    public String[] findWords(String[] words) {
        String s1="qwertyuiop";
        String s2="asdfghjkl";
        String s3="zxcvbnm";
        int n = words.length;
        String[] str=new String[n];

        int count1=0,count2=0,count3=0;
        for(int i=0;i<words.length;i++){
            String result="";
            String check=words[i];
            count1=0;
            count2=0;
            count3=0;
            for(int j=0;j<check.length();j++){
                char ch=Character.toLowerCase(check.charAt(j));
                if(s1.indexOf(ch) != -1){
                    count1++;
                }else if(s2.indexOf(ch) != -1){
                    count2++;
                }else if(s3.indexOf(ch) != -1){
                    count3++;
                }
            }
            if(count1==check.length() || count2==check.length() || count3==check.length()){
                result+=check;
                 } else result=null;

                 str[i]=result;
            
        }
       
            String[] cleanArr = Arrays.stream(str).filter(Objects::nonNull).toArray(String[]::new);
            return cleanArr;


        
    }
}
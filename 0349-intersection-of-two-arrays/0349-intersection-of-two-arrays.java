class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int[] min;
        int[] max;

        if (n1 >= n2) {
            max = nums1;
            min = nums2;
        } else {
            max = nums2;
            min = nums1;
        }
          Set<Integer> st = new HashSet<>();
        
          for(int i=0;i<min.length;i++){
            for(int j=0;j<max.length;j++){
                if(min[i]==max[j]){
                    st.add(min[i]);
                    break;
                }
            }
          }
          int[] result = new int[st.size()];
          int index=0;
          for(int i:st){
            result[index++] = i;
          }
          return result;
    }
}
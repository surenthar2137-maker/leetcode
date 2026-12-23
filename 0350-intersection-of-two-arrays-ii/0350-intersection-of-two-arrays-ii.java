class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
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
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<min.length;i++){
            for(int j=0;j<max.length;j++){
                if(min[i]==max[j]){
                    arr.add(min[i]);
                    max[j]=Integer.MIN_VALUE;
                    break;

                }
            }
        }
        int[] arr1 =new int[arr.size()];
        int index=0;
        for(int i:arr){
            arr1[index++] = i;
        }
        return arr1;

    }
}
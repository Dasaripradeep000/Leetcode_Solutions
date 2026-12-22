class Solution {
    public boolean uniformArray(int[] nums1) {
        int n = nums1.length;
        int[] nums2 = new int[n];
        for (int i=0; i<nums1.length; i++){
            for (int j=0; j< nums1.length; j++){
                if(nums1[i] %2==0){
                    nums2[i]=nums1[i];
                    break;
                   

                }
                else{
                    nums2[i] = nums1[i] - nums1[j];
                    if (nums2[i] % 2 == 0) {
                        break;
                    }
                    

                }
            }
        }
        int count=0;
        for(int i=0; i<nums2.length ;i++){
            if(nums2[i]%2==0){
                count++;
            }
        }
        if(count==nums2.length){
            return true;

        }
        else if(count==0){
            return true;
        }
        else {
            return false;
        }
    }
}

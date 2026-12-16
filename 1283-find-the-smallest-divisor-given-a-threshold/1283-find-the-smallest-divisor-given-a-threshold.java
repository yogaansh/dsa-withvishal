class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int start = 1;
        int max = 0;
        int ans = -1;
        for (int i=0; i<nums.length; i++){
            
            if(nums[i]>max){
                max = nums[i];
            }
        }

        int end = max;
      

        while(start<=end){
            int mid = start+(end-start)/2;
              int maxsum = 0;

            for(int i=0; i<nums.length; i++){
                int result = (nums[i]+mid-1)/mid;

                maxsum+=result;
                 
            }

            if(maxsum>threshold){
                start = mid+1;
            }
            else if(maxsum<=threshold){
                ans = mid;
                end = mid-1; 
            }
            
        }    
        return ans;
    
    }
}
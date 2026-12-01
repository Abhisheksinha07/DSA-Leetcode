class Solution {
    public void rotate(int[] nums, int k) {

    //     int n = nums.length;

    //     int result[] = new int[n];

    //    for(int i =0; i<n; i++){
    //     result[(i + k)% n] = nums[i];
    //    }
    //  for(int i = 0; i<n; i++){
    //     nums[i]= result[i];
    //  }
        int n = nums.length;

         k = k%n;
       
           reverse(nums, 0, n - 1);//reverse the whole array
             reverse(nums,0,k-1); //(after reversing the output at this step is (5,6,7,4,3,2,1))
         reverse(nums, k, n - 1); //reverse after k means ignore first 3 element then reverse rest element from 4 to 1 


    }
    public void reverse(int[] nums, int i, int j) {
        while (i < j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;

            i++;
            j--;
        }



    //     int n = nums.length;

    //     reverse(nums,0,n-1);
    //     reverse(nums,0,k-1);
    //     reverse(nums,k,n-1);
    // }

    // public void reverse(int[]nums , int i , int j){

    //     while(i<j){
    //         int temp = nums[i];
    //         nums[i]= nums[j];
    //         nums[j] = temp;
            
    //         i++;
    //         j--;
    //     }
    }
}
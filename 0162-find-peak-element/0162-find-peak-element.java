
// brute force tc = O(N) sc = O(1)
class Solution {
    public int findPeakElement(int[] nums) {

        //int n  = nums.length;
//         for(int i =0; i<n; i++){

//             if((i==0|| nums[i-1]<nums[i]) && (i== n-1 || nums[i+1]< nums[i])){ // i==0 and i== n-1 means we did not check for idx 0 and idx last

//                 return i;  // it return idx nums[i] return value
//             }
//         }
//         return -1;

//optimal  tc =O(logn) sc =O(1)

// int low =1 ;

// int high = n-2;
//       if(n==1){
//     return 0;
//       }

//       if(nums[0]>nums[1]){

//         return 0;
//       }
//       if(nums[n-1]>nums[n-2]){

//         return n-1;
//       }

//       while(low<=high){
// int mid = low +(high-low)/2;

// if(nums[mid] > nums[mid-1]&& nums[mid]>nums[mid+1]){

//     return mid;
// }
//     else  if(nums[mid]>nums[mid+1]){

//         high = mid-1;
//       }

//       else low = mid+1;
//       }
//       return -1;





    //   int max = Integer.MIN_VALUE;
    //   int maxidx =0;

    //   for(int i =0; i<nums.length; i++){

    //     if(nums[i]>max){

    //      max = Math.max(max,nums[i]);
    //     maxidx = i;
    //     }
        
    //   }

      //return maxidx;

// 



int low = 0;
int high = nums.length - 1;

while (low < high) {

    int mid = low + (high - low) / 2;

    if (nums[mid] > nums[mid + 1]) {
        high = mid;
    }
    else {
        low = mid + 1;
    }
}

return low;
    }
}
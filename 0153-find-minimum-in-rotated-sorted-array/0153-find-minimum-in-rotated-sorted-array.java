//brute force tc = O(N) and sc = O(1)

class Solution {
    public int findMin(int[] nums) {

       // int minval = Integer.MAX_VALUE;

//         for(int i =0 ; i<nums.length; i++){

//          minVal=   Math.min(minVal,nums[i]);
               
//         }
//  return minVal;

 //optimal O(logn) sc = O(1)

// int low =0; int high = nums.length-1;

// while(low<high){

//     int mid = low + (high - low) / 2;

//     // if(minval==nums[mid]){
//     //     return mid;
//     // }

//      if(nums[low]<=nums[high]){// we use = sign for a single value this is use to for left side sorted array
    
//     minval = Math.min(minval , nums[low]);

//     low = mid+1;
//     }
//     else {
//         minval = Math.min(minval, nums[mid]); // here we take nums[mid] because it is use whent right part is eleminated means right side is sorted so whenever the right side got eleminated the minimums value is present on mid because then the right side is sorted [2 , 4 , 5 , 7 , 9 ,] 2<9 yes it is right then it is sorted so see we eliminate the lowest value is mid the value is 2.
//     }
//     high = mid-1;
// }
// return minval;


// int low = 0, high = nums.length - 1;

//         // Binary search loop
//         while (low < high) {

//             // Calculate mid index
//             int mid = low + (high - low) / 2;

//             // Check which half to discard
//             if (nums[mid] > nums[high]) {

//                 // Minimum lies in right half
//                 low = mid + 1;

//             } else {

//                 // Minimum lies in left half (including mid)
//                 high = mid;
//             }
//         }

//         // Return the minimum element
//         return nums[low];



        int max = Integer.MAX_VALUE;

        for(int i =0; i<nums.length;i++){

           // if(max>nums[i]){

                 max = Math.min(nums[i],max);

                //min=nums[i];
            
        }
        return max;
    }
}
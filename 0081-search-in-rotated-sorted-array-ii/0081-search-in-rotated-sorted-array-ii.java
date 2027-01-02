// brute force TC = O(N) AND SC = O(1)

class Solution {
    public boolean search(int[] nums, int target) {

     //   for(int i =0; i<nums.length; i++){

        //     if(nums[i]== target){


        //         return true;
        //     }
        // }
        // return false;









// for(int i =0; i<nums.length; i++){

//     if(target == nums[i]){
//         return true;
//     }

// }

// return false;


int low =0;
int high = nums.length-1;

while(low<=high){

    int mid = low+(high-low)/2;

    if(nums[mid]==target){
        return true;
    }
// check kro duplicate value to nhi

if(nums[low]==nums[mid]&&nums[mid]==nums[high]){

    low++;
    high--;
}

// Check which half is sorted
    else if(nums[low] <= nums[mid]) {
    //check kro target value left mai hai to


    if(target>=nums[low]&&target<nums[mid]){

        high = mid-1;
    }
    else{
        low = mid+1;
    }
    }
    // agar target right mai hai to
else{
    if(target>nums[mid]&&target<=nums[high]){

        low=mid+1;
    }
    else{
        high = mid-1;
    }
}
}

return false;
    }
}
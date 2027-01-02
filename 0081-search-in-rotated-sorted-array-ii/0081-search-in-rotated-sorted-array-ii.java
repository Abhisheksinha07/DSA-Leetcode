// brute force TC = O(N) AND SC = O(1)

class Solution {
    public boolean search(int[] nums, int target) {

     //   for(int i =0; i<nums.length; i++){

        //     if(nums[i]== target){


        //         return true;
        //     }
        // }
        // return false;









for(int i =0; i<nums.length; i++){

    if(target == nums[i]){
        return true;
    }

}

return false;


    }
}
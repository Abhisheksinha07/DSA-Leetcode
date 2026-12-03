// class Solution {
//     public int[] rearrangeArray(int[] nums) {
        
//         int n = nums.length;
//         int[] result = new int[n];

//         int posIndex = 0;
//         int negIndex = 1;

//         for(int i = 0; i < n; i++) {
//             if(nums[i] > 0) {
//                 result[posIndex] = nums[i];
//                 posIndex += 2;
//             } else {
//                 result[negIndex] = nums[i];
//                 negIndex += 2;
//             }
//         }

//         return result;
//     }
// }


class Solution {
    public int[] rearrangeArray(int[] nums) {

        int n = nums.length;

        int[] pos = new int[n / 2];
        int[] neg = new int[n / 2];

        int p = 0, q = 0;

        // Step 1: Separate positives and negatives
        for(int i = 0; i < n; i++) {
            if(nums[i] > 0) {
                pos[p++] = nums[i];
            } else {
                neg[q++] = nums[i];
            }
        }

        // Step 2: Merge alternately
        int[] result = new int[n];
        int i = 0, j = 0, k = 0;

        while(i < pos.length && j < neg.length) {
            result[k++] = pos[i++];
            result[k++] = neg[j++];
        }

        return result;
    }
}
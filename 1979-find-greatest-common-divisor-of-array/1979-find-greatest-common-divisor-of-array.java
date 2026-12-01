// class Solution {
//     public int findGCD(int[] nums) {
//         Arrays.sort(nums);
//         int a=nums[0];
//         int b=nums[nums.length-1];
       
//             while (b != 0) {
//                 int temp = b;
//                 b = a % b;
//                 a = temp;
// }
//                   return a;
//         }
    
// }
class Solution {
    public int findGCD(int[] nums) {
        int min = nums[0];
        int max = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
            if (nums[i] > max) {
                max = nums[i];
            }
        }

        while (max != 0) {
            int temp = max;
            max = min % max;
            min = temp;
        }

        return min;
    }
}
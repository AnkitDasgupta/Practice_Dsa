package array;

public class MaximumSubArray {


        public static void main(String[] args) {

            int[] nums = {1,2,3,6,8,3};

            int result = maxSubArray(nums);

            System.out.println(result);
        }

        public static int maxSubArray(int[] nums) {

            int currentSum = nums[0];
            int maxSum = nums[0];

            for(int i = 1; i < nums.length; i++) {

                currentSum = Math.max(nums[i], currentSum + nums[i]);

                maxSum = Math.max(maxSum, currentSum);
            }

            return maxSum;
        }
    }


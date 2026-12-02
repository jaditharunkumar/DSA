package com.dsa;


//class Solution {
//    public static void main(String [] args){
//        int [] arr = {1,3,5};
//
//        Solution s = new Solution();
//        int result = s.numOfSubarrays(arr);
//
//        System.out.println(result);
//
//    }
//
//    public int numOfSubarrays(int[] arr) {
//        int count=0;
//
//        for(int i=0; i < arr.length; i++){
//            for(int j=i+1; j<=arr.length;j++){
//                int sum=0;
//                for(int k = i; k < j; k++){
//                    sum += arr[k];
//                }
//                    if(sum%2!=0){
//                        count++;
//                    }
//            }
//        }
//    return count;
//    }
//}
  class Solution {
    public int numOfSubarrays(int[] arr) {

        int even = 1;
        int odd = 0;
        int count = 0;
        int sum = 0;

        int mod = 1000000007;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (sum % 2 == 0) {
                count = (count + odd) % mod;
                even++;
            } else {
                count = (count + even) % mod;
                odd++;
            }
        }

        return count;
    }
}

class Solution {
    public int majorityElement(int[] nums) {
        int c =0;
        int elm =0 ;
         int n = nums.length;
        for ( int i =0;i<n; i++){
            if (c == 0){
                c =1;
                elm = nums[i];
            }
            else if (elm== nums[i]){
                c++;
            }
            else {
                c--;
            }
        }
        return elm;
    }
}
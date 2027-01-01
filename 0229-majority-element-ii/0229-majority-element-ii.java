class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int num1 = -1;
        int num2= -1;
        int count1 = 0;
        int count2 = 0;

        for(int i=0; i<n; i++){
            if(count1 == 0 && num2 != nums[i]){
                count1 = 1;
                num1 = nums[i];
            }
            else if(count2 == 0 && num1 != nums[i]){
                count2 = 1;
                num2 = nums[i];
            }
            else if(nums[i] == num1) count1++;
            else if(nums[i] == num2) count2++;
            else{
                count1--;
                count2--;
            }
        }
        List<Integer> res = new ArrayList<>();
        count1 = 0;
        count2 = 0;
        for(int i=0; i<n; i++){
            if(num1 == nums[i]) count1++;
            if(num2 == nums[i]) count2++;
        } 
        int min = n/3;
        if(count1 > min) res.add(num1);
        if(count2 > min && num2 != num1) res.add(num2);
     
        return res;
    }
}
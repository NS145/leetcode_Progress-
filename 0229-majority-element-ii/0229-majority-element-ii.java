class Solution {
    public List<Integer> majorityElement(int[] nums) {
    int n = nums.length;
    int ele1 = -1;
    int ele2 = -1;
    int cnt1 = 0;
    int cnt2 = 0;
    for(int check : nums){
        if(ele1 == check) cnt1++;
        else if(ele2 == check) cnt2++;
        else if(cnt1 == 0){
            ele1 = check;
            cnt1++;
        }
        else if(cnt2 == 0){
            ele2 = check;
            cnt2++;
        }
        else{
            cnt1--;
            cnt2--;
        }
    }
    ArrayList<Integer> result = new ArrayList<>();
    cnt1 = 0;
    cnt2 = 0;
    for(int ele : nums){
        if(ele1 == ele) cnt1++;
        else if(ele2 == ele) cnt2++;
    }
    if(cnt1 > n/3) result.add(ele1);
    if(cnt2 > n/3) result.add(ele2);
    java.util.Collections.sort(result);
    return result;
    }
}
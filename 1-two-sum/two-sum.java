class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer ,Integer> map=new HashMap<>();
        int arr[]={-1,-1};
        for(int i=0;i<nums.length;i++){
            int a=nums[i];
            int more=target-nums[i];
            if(map.containsKey(more)){
               arr[0]=map.get(more);
               arr[1]=i;
               return arr;
            }
            map.put(a,i);
        }
        return arr;
    }
}
class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        List<List<Integer>>result=new ArrayList<>();
        boolean use[]=new boolean[n];
        List<Integer> curr=new ArrayList<>();
        backtrack(result,new ArrayList<>(),use,nums);
        return result;
    }
    void backtrack (List<List<Integer>>result,List<Integer>curr,boolean use[],int nums[]){
        if(curr.size()==nums.length){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(use[i])continue;
            if(i>0 && nums[i]==nums[i-1] && !use[i-1])continue;
            use[i]=true;
            curr.add(nums[i]);
            backtrack(result,curr,use,nums);
            curr.remove(curr.size()-1);
            use[i]=false;
        }
    }
}
class Solution {
    List<List<Integer>> arr = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        boolean[] used = new boolean[nums.length];
        backtrack(nums,new ArrayList<>(),used);
        return arr;
        
    }
    public void backtrack(int[] nums,ArrayList<Integer> temp,boolean[]used){
        if(temp.size()==nums.length){
            arr.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!used[i]){

                //choose
                used[i]=true;
                temp.add(nums[i]);

                //explore
                backtrack(nums,temp,used);

                //backtrack
                temp.remove(temp.size()-1);
                used[i]=false;
            }
        }
    }
}
class Solution {
    public int minimumDistance(int[] nums) {
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        HashMap<Integer,ArrayList<Integer>>map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.putIfAbsent(nums[i],new ArrayList<>());

            ArrayList<Integer> list = map.get(nums[i]);
            list.add(i);
            int size = list.size();
            if(size>=3){
                int distance = 2 * (list.get(size-1)-list.get(size-3));
                min = Math.min(min,distance);
            }
        }
        return min==Integer.MAX_VALUE ? -1 : min;
    }
}
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer , Integer> table = new HashMap<>() ;
        for ( int i = 0 ; i < nums.length ; i++ ){
            int compliment = target - nums[i] ;
            if ( table.containsKey(compliment) ){
                return new int[]{table.get(compliment) , i} ;
            }
            table.put(nums[i],i) ;
        }
        return new int[]{} ;
    }
}
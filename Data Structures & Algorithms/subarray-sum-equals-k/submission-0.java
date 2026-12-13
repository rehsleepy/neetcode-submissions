class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int prefix=0;
        map.put(0,1);
        int prefixSum=0;
        int count=0;
        for(int num: nums){
            prefixSum+=num;
            int difference=prefixSum-k;
            if(map.containsKey(difference)){
                count+=map.get(difference);
            }
            map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
}
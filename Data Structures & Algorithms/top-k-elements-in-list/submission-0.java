class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }else{
                map.put(num,1);
            }
        }
        int ans[] = new int[k];
        for(int i=0;i<k;i++){
            int maxfreq=0;
            int element=0;
            for(int key:map.keySet()){
                if(map.get(key)>maxfreq){
                    maxfreq=map.get(key);
                    element=key;
                }
            }
            ans[i]=element;
            map.remove(element);
        }
        return ans;
    }
}

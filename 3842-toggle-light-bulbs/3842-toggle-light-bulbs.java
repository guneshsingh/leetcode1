class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        int n=bulbs.size();
        List<Integer> ans=new ArrayList<>();
        Map<Integer,Integer> frequency_map=new HashMap<>();
        if(n==1){
            return bulbs;
        }
        for(int i=0;i<n;i++){
            frequency_map.put(bulbs.get(i),frequency_map.getOrDefault(bulbs.get(i),0)+1);
        }
        for(Map.Entry<Integer,Integer>x:frequency_map.entrySet()){
            if(x.getValue()%2!=0){
                ans.add(x.getKey());
            }
        }
        Collections.sort(ans);
        return ans;
    }
}
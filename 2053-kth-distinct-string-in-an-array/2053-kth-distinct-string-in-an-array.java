class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer>freq_map=new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            freq_map.put(arr[i],freq_map.getOrDefault(arr[i],0)+1);
        }
        List<String> freq = new ArrayList<>();
        for(Map.Entry<String,Integer>x:freq_map.entrySet()){
            if(x.getValue()==1){
                freq.add(x.getKey());
            }
        }
        System.out.print(freq);
        if(freq.size()<k){
            return "";
        }
        return freq.get(k-1);
    }
}
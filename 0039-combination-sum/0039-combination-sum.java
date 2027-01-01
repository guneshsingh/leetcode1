class Solution {
     public void rec(int idx,int[] candidates,int target,List<List<Integer>> ans,List<Integer>ds)
    {int n=candidates.length;
        if(idx==n){
            if(target==0){
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        if(candidates[idx]<=target){
            ds.add(candidates[idx]);
            rec(idx,candidates,target-candidates[idx],ans,ds);
            ds.remove(ds.size()-1);
        }
        rec(idx+1,candidates,target,ans,ds);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        rec(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }
   
}
class Solution {
    public void subtreeSum(TreeNode root,int[] sum){
        if(root==null){
            return;
        }
        sum[0]+=root.val;
        subtreeSum(root.left,sum);
        subtreeSum(root.right,sum);
    }
    public void traverse(TreeNode root,ArrayList<Integer> subsum){
        if(root==null){
            return;
        }
        int[] sum = {0};
        subtreeSum(root,sum);
        subsum.add(sum[0]);
        traverse(root.left,subsum);
        traverse(root.right,subsum);
    }
    public int[] findFrequentTreeSum(TreeNode root) {
        if(root.left==null && root.right==null){
            int[] res = {root.val};
            return res;
        }
        ArrayList<Integer> subsum = new ArrayList<>();
        traverse(root,subsum);
        int[] arr = new int[subsum.size()];
        for(int i=0;i<subsum.size();i++){
            arr[i] = subsum.get(i);
        }
        Arrays.sort(arr);
        ArrayList<Integer> result = new ArrayList<>();
        int val = arr[0];
        int count = 0;
        for(int i=0;i<subsum.size();i++){
            if(arr[i]==val){
                count++;
            }
            if(arr[i]!=val){
                result.add(arr[i-1]);
                result.add(count);
                val = arr[i];
                count = 1;
            }
        }
        result.add(val);
        result.add(count);
        int max = result.get(1);
        for(int i=1;i<result.size();i+=2){
            if(max<result.get(i)){
                max = result.get(i);
            }
        }
        ArrayList<Integer> res = new ArrayList<>();
        for(int i=1;i<result.size();i+=2){
            if(result.get(i)==max){
                res.add(result.get(i-1));
            }
        }
        int[] r = new int[res.size()];
        for(int i=0;i<res.size();i++){
            r[i] = res.get(i);
        }
        return r;
    }
}

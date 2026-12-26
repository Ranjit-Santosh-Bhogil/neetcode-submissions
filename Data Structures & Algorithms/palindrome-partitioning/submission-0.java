class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> curr = new ArrayList<>();
        helper(s,curr,ans);
        return ans;
    }

    public void helper(String s,List<String> curr,
    List<List<String>> ans){
        
        if(s.length()==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<s.length();i++){
            String part = s.substring(0,i+1);
            if(isPalindrome(part)){
                curr.add(part);
                helper(s.substring(i+1),curr,ans);
                curr.remove(curr.size()-1);
            }
        }
    }
    public boolean isPalindrome(String part){
        if(part.length()==0){
            return true;
        }

        int s=0;
        int e = part.length()-1;
        while(s<=e){
            if(part.charAt(s)!=part.charAt(e)){
                return false;
            }
            s++;
            e--;
        }
        return true;
    }
}

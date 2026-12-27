class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.length()==0){
            return new ArrayList<>();
        }

        Map<Character, String> map = new HashMap<>();
            map.put('2', "abc");
            map.put('3', "def");
            map.put('4', "ghi");
            map.put('5', "jkl");
            map.put('6', "mno");
            map.put('7', "pqrs");
            map.put('8', "tuv");
            map.put('9', "wxyz");

            List<String>ans = new ArrayList<>();

            helper(0,digits,map,ans,"");
            return ans;
    }
    public void helper(int i,String d,Map<Character,
    String>map,List<String>ans,String curr){
            
        if(curr.length()==d.length()){
            ans.add(curr);
            return;
        }

        for(char ch:map.get(d.charAt(i)).toCharArray()){
            helper(i+1,d,map,ans,curr+ch);
        }
    }
}

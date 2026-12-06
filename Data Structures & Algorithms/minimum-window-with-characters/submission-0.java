class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length()){
            return "";
        }
        HashMap<Character,Integer> map = new HashMap<>();

        int minLen = Integer.MAX_VALUE;
        int st=-1;
        int count = 0;
        int n = s.length();
        int m = t.length();
        int l=0,r=0;

        for(char ch : t.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        while(r<n){
            char ch = s.charAt(r);
            if(map.getOrDefault(ch,0)>0){
                count++;
            }
            map.put(ch,map.getOrDefault(ch,0)-1);

            while(count==m){
                if(r-l+1<minLen){
                    minLen=r-l+1;
                    st = l;
                }

                char c = s.charAt(l);
                map.put(c,map.get(c)+1);

                if(map.getOrDefault(c,0)>0){
                    count--;
                }
                l++;
            }
            r++;
        }
        if(st==-1){
            return "";
        }
        String result = s.substring(st, st + minLen);
        return result; 
    }
}

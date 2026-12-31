class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if(digits.length() == 0) return res;
        Map<Character,String> map = new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
    List<String> list = new ArrayList<>();
    for(char c : digits.toCharArray()){
        list.add(map.get(c));
    }
    dfs(0,list,res,new StringBuilder());
    return res;
}
    public void dfs(int index, List<String> list, List<String> res, StringBuilder s){
        if(index == list.size()){
            res.add(s.toString());
            return;
        }

        for(char c : list.get(index).toCharArray()){
            s.append(c);
            dfs(index+1,list,res,s);
            s.deleteCharAt(s.length() - 1);
        }
    }
}

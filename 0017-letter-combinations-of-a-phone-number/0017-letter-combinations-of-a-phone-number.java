class Solution {
    public List<String> result = new ArrayList<>();
    
    public String[] comboMap = new String[] {"0", "1", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0) return result;
        backtrack(0, "", digits);
        return result;
    }

    private void backtrack(int i, String currStr, String digits){
        if(currStr.length() == digits.length()){
            result.add(currStr);
            return;
        }
        String chars = comboMap[digits.charAt(i) - '0'];
        for(char c : chars.toCharArray()){
            backtrack(i+1, currStr + c, digits);
        }
    }
}

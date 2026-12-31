class Solution {
    public String solution(int q, int r, String code) {
        String answer = "";
        for(int i = r; i < code.length(); i += q){
            char c = code.charAt(i);
            answer += String.valueOf(c);
        }
        return answer;
    }
}
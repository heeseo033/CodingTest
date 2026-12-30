class Solution {
    public String solution(String my_string, int s, int e) {
        String answer = "";
        for(int i = 0; i < s; i++){
            char c = my_string.charAt(i);
            answer += String.valueOf(c);
        }
        for(int i = e; i >= s; i--){
            char c = my_string.charAt(i);
            answer += String.valueOf(c);
        }
        for(int i = e + 1; i < my_string.length(); i++){
            char c = my_string.charAt(i);
            answer += String.valueOf(c);
        }
        return answer;
    }
}
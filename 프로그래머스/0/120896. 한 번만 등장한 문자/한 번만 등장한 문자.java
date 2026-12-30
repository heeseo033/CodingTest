import java.util.Arrays;
class Solution {
    public String solution(String s) {
        String answer = "";
        for(int i = 0; i < s.length(); i++){
            boolean b = true;
            char c = s.charAt(i);
            for(int j = 0; j < s.length(); j++){
                char d = s.charAt(j);
                if(c == d && i != j){
                    b = false;
                }
            }
            if(b){
                answer += String.valueOf(c);
            }
        }
        char[] a = answer.toCharArray();
        Arrays.sort(a);
        answer = "";
        for(int i = 0; i < a.length; i++){
            answer += a[i];
        }
        return answer;
    }
}
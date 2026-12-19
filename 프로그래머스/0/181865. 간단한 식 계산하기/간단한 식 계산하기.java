import java.util.StringTokenizer;
class Solution {
    public int solution(String binomial) {
        int answer = 0;
        StringTokenizer st = new StringTokenizer(binomial, " ");
        int num1 = Integer.parseInt(st.nextToken());
        String op = st.nextToken();
        int num2 = Integer.parseInt(st.nextToken());
        
        switch(op){
            case "+" : 
                answer = num1 + num2; break;
            case "-" :
                answer = num1 - num2; break;
            case "/" :
                answer = num1 / num2; break;
            case "%" : 
                answer = num1 % num2; break;
            case "*" : 
                answer = num1 * num2; break;
        }
        return answer;
    }
}
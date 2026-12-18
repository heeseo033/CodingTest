import java.util.StringTokenizer;
class Solution {
    public int solution(String s) {
        int answer = 0;
        StringTokenizer st = new StringTokenizer(s, " ");
        String to = null;
        while(st.hasMoreTokens()){
            String ss = st.nextToken();
            try{
                int number = Integer.parseInt(ss);
                answer += number;
                
            }catch(NumberFormatException e){
                if(to != null){
                    int num = Integer.parseInt(to);
                    answer -= num;
                }
            }
            to = ss;
        }
        return answer;
    }
}
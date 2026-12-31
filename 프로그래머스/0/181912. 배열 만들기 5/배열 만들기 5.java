import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> solution(String[] intStrs, int k, int s, int l) {
        ArrayList<Integer> answer = new ArrayList<>();
        String n = "";
        
        for(int i = 0; i < intStrs.length; i++){
            for(int j = s; j < s + l; j++){
                char c = intStrs[i].charAt(j);
                n += String.valueOf(c);
            }
            int num = Integer.parseInt(n);
            if(k < num){
                answer.add(num);
            }
            n = "";
        }
        return answer;
    }
}
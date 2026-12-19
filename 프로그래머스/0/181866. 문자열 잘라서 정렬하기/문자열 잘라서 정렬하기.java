import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public ArrayList<String> solution(String myString) {
        ArrayList<String> answer = new ArrayList<>();
        StringTokenizer st = new StringTokenizer(myString, "x");
        while(st.hasMoreTokens()){
            answer.add(st.nextToken());
        }
        answer.sort(Comparator.naturalOrder());
        return answer;
    }
}
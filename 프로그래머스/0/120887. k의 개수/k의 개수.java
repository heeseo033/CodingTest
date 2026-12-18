class Solution {
    public int solution(int i, int j, int k) {
        int answer = 0;
        for(int n = i; n < j + 1; n++){
            String s = String.valueOf(n);
            for(int t = 0; t < s.length(); t++){
                char c = s.charAt(t);
                char tar = String.valueOf(k).charAt(0);
                if(c == tar){
                    answer++;
                }
            }
        }
        return answer;
    }
}
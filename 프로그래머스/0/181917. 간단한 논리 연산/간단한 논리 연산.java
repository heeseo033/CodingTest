class Solution {
    public boolean solution(boolean x1, boolean x2, boolean x3, boolean x4) {
        boolean answer = false;
        boolean xy1 = false;
        boolean xy2 = false;
        if(x1 || x2){
            xy1 = true;
        }
        if(x3 || x4){
            xy2 = true;
        }
        if(xy1 && xy2){
            answer = true;
        }
        return answer;
    }
}
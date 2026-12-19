class Solution {
    public int[] solution(int[] arr, int n) {
        int num = arr.length;
        int[] answer = new int[num];
        for(int i = 0; i < arr.length; i++){
            answer[i] = arr[i];
        }
        if(num % 2 != 0){
            for(int i = 0; i < arr.length; i += 2){
                answer[i] += n;
            }
        }
        else{
            for(int i = 1; i < arr.length; i+= 2){
                answer[i] += n;
            }
        }
        return answer;
    }
}
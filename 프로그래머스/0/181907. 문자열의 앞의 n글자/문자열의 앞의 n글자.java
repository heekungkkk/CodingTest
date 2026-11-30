class Solution {
    public String solution(String my_string, int n) {
        String answer = "";
        int a = 0;
        for(int i = 0; i < n; i ++){
            answer += my_string.charAt(a);
            a ++;
        }
        return answer;
    }
}
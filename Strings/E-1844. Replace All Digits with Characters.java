class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        for(int i=0; i<n; i++){
            if(i%2 != 0){
                arr[i] = shift(arr[i-1], arr[i] - '0');
            }
        }
        return new String(arr);
    }
    public char shift(Character ch, int val){
        return (char)(ch + val);
    }
}

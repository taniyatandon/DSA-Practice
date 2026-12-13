class Solution {
    public String replaceDigits(String s) {
        char[] arr=s.toCharArray();
        for (int i = 1; i < arr.length; i += 2) {
            int n = arr[i] - '0';
            arr[i] = (char) (arr[i - 1] + n);
        }
        return new String(arr);
    }
}
class Solution {
    public int maximum69Number (int num) {
        String sc = String.valueOf(num).replaceFirst("6","9");
        return Integer.parseInt(sc);
    }
}
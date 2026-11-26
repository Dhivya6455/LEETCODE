class Solution {
    public int reverse(int x) {
        String s = String.valueOf(x);
        String str = "";

        for(int i = s.length()-1; i >= 0; i--) {
            if(Character.isDigit(s.charAt(i))) {
                str += s.charAt(i);
            }
        }

        long rev = Long.parseLong(str);

        if(x < 0) {
            rev = -rev;
        }

        if(rev > Integer.MAX_VALUE || rev < Integer.MIN_VALUE) {
            return 0;
        }

        return (int)rev;
    }
}
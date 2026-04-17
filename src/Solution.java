class Solution {
    public int romanToInt(String s) {
        int num = 0;
        for (int i = 0; i < s.length(); i++) {
            if (i < s.length()-1) {
                switch (s.charAt(i)) {
                    case 'I':
                        if (s.charAt(i + 1) == 'V') {
                            num -= 1;
                        } else if (s.charAt(i + 1) == 'X') {
                            num -= 1;
                        } else num++;
                        break;
                    case 'V':
                        num += 5;
                        break;
                    case 'X':
                        if (s.charAt(i + 1) == 'L') {
                            num -= 10;
                        } else if (s.charAt(i + 1) == 'C') {
                            num -= 10;
                        } else num += 10;
                        break;
                    case 'L':
                        num += 50;
                        break;
                    case 'C':
                        if (s.charAt(i + 1) == 'D') {
                            num -= 100 ;
                        } else if (s.charAt(i + 1) == 'M') {
                            num -= 100 ;
                        } else num += 100;
                        break;
                    case 'D':
                        num += 500;
                        break;
                    case 'M':
                        num += 1000;
                        break;
                }
            } else {
                switch (s.charAt(i)) {
                    case 'I':
                        num++;
                        break;
                    case 'V':
                        num += 5;
                        break;
                    case 'X':
                        num += 10;
                        break;
                    case 'L':
                        num += 50;
                        break;
                    case 'C':
                        num += 100;
                        break;
                    case 'D':
                        num += 500;
                        break;
                    case 'M':
                        num += 1000;
                        break;
                }

            }

        }
        return num;
    }
}
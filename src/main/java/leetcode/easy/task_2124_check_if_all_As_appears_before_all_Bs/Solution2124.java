package leetcode.easy.task_2124_check_if_all_As_appears_before_all_Bs;

public class Solution2124 {

    public boolean checkString(String s) {

        int lastA = -1;
        int firstB = -1;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            switch (current) {
                case 'a' -> lastA = i;
                case 'b' -> {
                    if (firstB == -1) {
                        firstB = i;
                    }
                }
                default -> throw new IllegalArgumentException("Unexpected character in input string: " + current);
            }
        }

        return firstB == -1 || lastA == -1 || firstB > lastA;

    }
}

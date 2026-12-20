package leetcode.easy.task_1961_check_if_string_is_a_prefix_of_array;

public class Solution1961 {

    public boolean isPrefixString(String s, String[] words) {

        StringBuilder prefix = new StringBuilder();
        for(String word:words){
            prefix.append(word);
            if (prefix.length() >= s.length()){
                break;
            }
        }
        return s.contentEquals(prefix);
    }
}

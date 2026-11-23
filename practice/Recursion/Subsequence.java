package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Subsequence {

    public static void solve(String s, int idx, StringBuffer str, List<String> ans) {
        //base case
        if(idx == s.length()) {
            ans.add(new String(str));
            return;
        }

        for(int i=idx; i<s.length(); i++) {
            str.append(s.charAt(i));

            solve(s, i+1, str, ans);

            str.deleteCharAt(i);
        }
    }

    public static void main(String[] args) {
        String s = "abc";

        List<String> ans = new ArrayList<>();

        solve(s, 0, new StringBuffer(), ans);

        System.out.println(ans);
    }
}

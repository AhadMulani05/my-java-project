package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Timepass {
    public static void solve(String s, int i, StringBuffer temp, List<String> ans) {
        //base case
        if(i == s.length()) {
            ans.add(new String(temp));
            return;
        }

        temp.append(s.charAt(i));
        solve(s, i+1, temp, ans);

        temp.deleteCharAt(temp.length() - 1);
        solve(s, i+1, temp, ans);
    }

    public static void main(String[] args) {
        String s = "abc";

        List<String> ans = new ArrayList<>();

        solve(s,0, new StringBuffer(), ans);

        System.out.println(ans);
    }
}

package Udemy.Module5_SearchAndSort;

import java.util.Arrays;

public class Problem5_LexicographicallySmallestString {

    public static void lexicographicallySmallestString (String[] str) {

        Arrays.sort(str, (a, b) -> {
            return (a.concat(b)).compareTo(b.concat(a));
        });
    }

    public static void main (String[] args) {

        String[] str;

        // [a, aba, ab]
        str = new String[]{"a", "ab", "aba"};
        lexicographicallySmallestString(str);
        System.out.println(Arrays.toString(str));

        // [ba, b]
        str = new String[]{"b", "ba"};
        lexicographicallySmallestString(str);
        System.out.println(Arrays.toString(str));
    }
}

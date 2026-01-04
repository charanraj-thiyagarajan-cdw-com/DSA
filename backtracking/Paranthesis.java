package backtracking;

public class Paranthesis {
    public static void main(String[] args) {
        int n = 3;
        StringBuilder sb = new StringBuilder();
        generate(sb, 0, 0, n);
    }

    static void generate(StringBuilder sb, int open, int close, int n) {

        if (sb.length() == 2 * n) {
            System.out.println(sb.toString());
            return;
        }

        if (open < n) {
            sb.append('(');
            generate(sb, open + 1, close, n);
            sb.deleteCharAt(sb.length() - 1);
        }

        if (close < open) {
            sb.append(')');
            generate(sb, open, close + 1, n);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}

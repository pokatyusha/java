package lr2.timus;

import java.io.BufferedReader;
import java.io.InputStreamReader;

// https://acm.timus.ru/problem.aspx?space=1&num=1226&locale=ru
public class timus_1226 {
    static boolean isLetter(char c) {
        return (c >= 'a' && c <= 'z') ||
                (c >= 'A' && c <= 'Z');
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        String line;

        while ((line = br.readLine()) != null) {

            StringBuilder word = new StringBuilder();
            StringBuilder ans = new StringBuilder();

            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);

                if (isLetter(c)) {
                    word.append(c);
                } else {
                    ans.append(word.reverse());
                    word.setLength(0);

                    ans.append(c);
                }
            }

            ans.append(word.reverse());

            System.out.println(ans);
        }
    }
}

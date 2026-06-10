package lr2;

public class Example2 {
    public static String getEncryptString(String text, int shift) {
        char[] src = text.toCharArray();
        long[] temp = new long[src.length];
        char[] out = new char[src.length];

        for (int i = 0; i < src.length; i++) {
            temp[i] = src[i] + shift;
            out[i] = (char) temp[i];
        }

        return new String(out);
    }

    public static void main(String[] args) {
        String result = getEncryptString("Hello", 3);
        System.out.println(result);
    }
}


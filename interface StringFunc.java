interface StringFunc {
    String func(String s);
}

public class FuncDemo {

    static String changeStr(StringFunc sf, String s) {
        return sf.func(s);
    }

    static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static void main(String[] args) {
        String text = "Лямбда в Java";

        String upper = changeStr(s -> s.toUpperCase(), text);
        System.out.println(upper);

        String rev = changeStr(FuncDemo::reverse, text);
        System.out.println(rev);

        String noSpaces = changeStr(new StringFunc() {
            public String func(String s) {
                return s.replace(" ", "-");
            }
        }, text);
        System.out.println(noSpaces);
    }
}
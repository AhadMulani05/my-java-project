import java.util.function.Function;

public class FunctionFunctionalInterface {
    public static void main(String[] args) {
        Function<Integer, String> convert = num -> "The num is: " + num;

        System.out.println(convert.apply(100));

        Function<Integer, Integer> sqr = num -> num * num;

        System.out.println(sqr.apply(15));

        Function<String, Integer> convert1 = str -> Integer.parseInt(str);

        System.out.println(convert1.apply("23"));

        //andThen()
        Function<Integer, Integer> mul = num -> num * 2;
        Function<Integer, Integer> add = num -> num + 10;
        Function<Integer, Integer> result = mul.andThen(add);
        System.out.println(result.apply(5));

        //compose()
        Function<Integer, Integer> result1 = mul.compose(add);
        System.out.println(result1.apply(5));

        //identity()
        Function<String, String> ans = Function.identity();
        System.out.println(ans.apply("Ahad"));
    }
}

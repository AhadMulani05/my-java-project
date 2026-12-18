import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateFuntion {
    public static void main(String[] args) {
        Predicate<Integer> isEven = num -> num % 2 == 0;

        System.out.println(isEven.test(2));
        System.out.println(isEven.test(13));

        Predicate<Integer> canVote = age -> age >= 18;

        System.out.println(canVote.test(10));
        System.out.println(canVote.test(42));

        Predicate<Integer> check = num -> num > 15;

        //and
        Predicate<Integer> result = isEven.and(check);
        System.out.println(result.test(10));
        System.out.println(result.test(20));

        //or
        Predicate<Integer> result2 = isEven.or(check);
        System.out.println(result2.test(10));
        System.out.println(result2.test(20));

        //negative
        System.out.println(isEven.negate().test(20));

        //isEqual
        Predicate<String> checking = Predicate.isEqual("Ahad");
        System.out.println(checking.test("Ahad"));
        System.out.println(checking.test("Mulani"));

        solve();
    }

    public static void solve() {
        List<Integer> list = Arrays.asList(10, 15, 20, 25, 30);

        Predicate<Integer> isEven = num -> num % 2 == 0;

        for(int num : list) {
            if(isEven.test(num)) {
                System.out.println(num);
            }
        }
    }
}

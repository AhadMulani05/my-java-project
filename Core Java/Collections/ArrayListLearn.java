import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListLearn {
    public static void main(String[] args) {
        ArrayList<String> product = new ArrayList();

        product.add("milk");
        product.add("bread");
        product.add("egg");
        product.add("oil");
        product.add("cookie");

        for(String prod : product) {
            System.out.println(prod);
        }

        product.add("fruits");

        product.remove("cookie");

        System.out.println(product.contains("milk"));

        System.out.println(product.size());

        System.out.println(product);

        Iterator<String> itr = product.iterator();

        while(itr.hasNext()) {
            String item = itr.next();

            System.out.println(item);
        }

        ListIterator<String> litr = product.listIterator();

        while(litr.hasNext()) {
            System.out.println(litr.next());
        }

        while (litr.hasPrevious()) {
            System.out.println(litr.previous());
        }
    }
}

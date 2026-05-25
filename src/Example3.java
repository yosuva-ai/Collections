import java.util.ArrayList;
import java.util.Iterator;

public class Example3 {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();
        arr.add("Jo");
        arr.add("sh");
        arr.add("ua");

        Iterator<String> it = arr.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }
    }
}

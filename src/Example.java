import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;

public class Example {
    public static void main(String[] args) {
//        Stack<Integer> stk = new Stack<>();
//        stk.push(1);
//        stk.push(2);
//        System.out.println(stk.peek());
//        stk.pop();
//        System.out.println(stk);

        LinkedList<Integer> i = new LinkedList<>();
        i.add(1);
        i.add(2);
        i.add(3);

        Iterator<Integer> j = i.iterator();

        while (j.hasNext()){
            System.out.println(j.next());
        }
    }
}

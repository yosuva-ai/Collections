import java.util.HashSet;

public class Example1 {
    public static void main(String[] args) {
        HashSet<Integer> hsh = new HashSet<>();
        hsh.add(1);
        hsh.add(2);
        hsh.add(1);
        System.out.println(hsh);
    }
}

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int count = 100;
        //flag --count
        for (int i = 0; i < args.length; i++) {
            if ("--count".equals(args[i])) {
                count = Integer.parseInt(args[++i]);
            }
        }
        List<Contestant> contestants = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            contestants.add(new Contestant());
        }
        contestants.sort(new ContestantComparator());
        //contestants.forEach(System.out::println);
        System.out.println("----Top 11 Contestants----");
        for (Contestant contestant : contestants.reversed().subList(0,11)) {
            System.out.println(contestant);
        }
    }
}
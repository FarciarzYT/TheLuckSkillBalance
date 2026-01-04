import java.util.Comparator;

class ContestantComparator implements Comparator<Contestant> {
    @Override
    public int compare(Contestant a, Contestant b) {
        return Integer.compare(a.getSkill() + a.getLuck(),b.getLuck() + b.getSkill());
    }
}


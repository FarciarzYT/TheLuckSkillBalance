public class Contestant {
    private final int skill;
    private final int luck;

    public Contestant() {
        this.skill = (int) (Math.random() * 100) + 1;
        this.luck = (int) (Math.random() * 5) + 1;
    }

    public int getSkill() {
        return skill;
    }

    public int getLuck() {
        return luck;
    }

    @Override
    public String toString() {
        return String.format("{skill: %3d |luck: %3d }", skill, luck);
    }
}


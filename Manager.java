public class Manager extends Employee {
    int
            team;

    public Manager(
            int id, String name, String d, double s, int t) {
        super(id, name, d, s);

        team = t;
    }

    public int getTeamSize() { return team; }

    public void setTeamSize(
            int t) {
        if (t < 0) throw new IllegalArgumentException("bad");
        team = t;
    }

    public double
    getBonus() {
        return getSalary() * 0.15;
    }

    public String
    toString() {
        return super.toString() + " team:" + team;
    }


}
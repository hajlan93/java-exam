public class Intern extends Employee {
    String uni;
    public Intern(int id, String name, String d, double s, String u)
    {
        super(id, name, d, s);
        uni = u;
    }
    public String getUniversity() { return uni; }
    public void setUniversity(String u) {
        if (u ==null) throw new IllegalArgumentException("bad");
        uni = u;
    }
    public double getBonus() {
        return 0;

    }

    public String toString() {
        return super.toString() + " uni:" + uni;
    }
    
}
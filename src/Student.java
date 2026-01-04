public class Student {
    private int id;
    private String name;
    private String department;
    private int[] marks;

    public Student(int id, String name, String department, int[] marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int[] getMarks() {
        return marks;
    }

    public int getTotal() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        return total;
    }

    public double getPercentage() {
        return getTotal() / (double) marks.length;
    }

    public String getGrade() {
        double per = getPercentage();
        if (per >= 90) return "A";
        else if (per >= 75) return "B";
        else if (per >= 60) return "C";
        else if (per >= 40) return "D";
        else return "Fail";
    }
}

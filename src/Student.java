

public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id.trim();
        }
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major != null && !major.trim().isEmpty()) {
            this.major = major.trim();
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        updateGPA(gpa);
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits >= 0) {
            this.credits = credits;
        }
    }

    public void addCredits(int c) {
        if (c > 0) {
            this.credits += c;
        }
    }

    public void updateGPA(double newGPA) {
        if (newGPA >= 0.0 && newGPA <= 4.0) {
            this.gpa = newGPA;
        }
    }

    public boolean isHonors() {
        return this.gpa >= 3.5;
    }

    @Override
    public String toString() {
        return "Student{id='" + id + "', name='" + name + "', major='" + major +
                "', gpa=" + String.format("%.2f", gpa) + ", credits=" + credits +
                ", honors=" + isHonors() + "}";
    }
}
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int arraySize) {
        this.courseName = courseName;
        this.instructor = instructor;
        int safeSize = Math.max(1, arraySize);
        this.students = new Student[safeSize];
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName != null && !courseName.trim().isEmpty()) {
            this.courseName = courseName.trim();
        }
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        if (instructor != null && !instructor.trim().isEmpty()) {
            this.instructor = instructor.trim();
        }
    }

    public Student[] getStudents() {
        return students;
    }

    public boolean addStudent(Student s, int index) {
        if (s == null) {
            return false;
        }
        if (index < 0 || index >= students.length) {
            return false;
        }
        students[index] = s;
        return true;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student top = null;
        for (Student s : students) {
            if (s != null) {
                if (top == null || s.getCredits() > top.getCredits()) {
                    top = s;
                }
            }
        }
        return top;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (Student s : students) {
            if (s != null) {
                enrolled++;
            }
        }
        return "Course{courseName='" + courseName + "', instructor='" + instructor +
                "', enrolled=" + enrolled + "/" + students.length +
                ", avgGPA=" + String.format("%.2f", courseAverageGPA()) + "}";
    }
}

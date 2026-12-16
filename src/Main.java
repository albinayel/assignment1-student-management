public class Main {
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student best = null;
        for (Student s : arr) {
            if (s != null) {
                if (best == null || s.getGpa() > best.getGpa()) {
                    best = s;
                }
            }
        }
        return best;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aruzhan S.", "STU001", "Smart Technologies");
        Student s2 = new Student("Daniyar K.", "STU002", "Computer Science");
        Student s3 = new Student("Madina T.", "STU003", "Information Systems");
        Student s4 = new Student("Timur B.", "STU004", "Data Science");
        Student s5 = new Student("Aliya N.", "STU005", "Software Engineering");

        s1.updateGPA(3.85);
        s1.addCredits(18);

        s2.updateGPA(3.40);
        s2.addCredits(21);

        s3.updateGPA(3.92);
        s3.addCredits(24);

        s4.updateGPA(3.10);
        s4.addCredits(15);

        s5.updateGPA(3.60);
        s5.addCredits(20);

        System.out.println("--- Student Details ---");
        Student[] roster = {s1, s2, s3, s4, s5};
        for (Student s : roster) {
            System.out.println(s);
        }

        Course oopCourse = new Course("Object-Oriented Programming", "Dr. K. Omarov", 6);
        oopCourse.addStudent(s1, 0);
        oopCourse.addStudent(s2, 1);
        oopCourse.addStudent(s3, 2);
        oopCourse.addStudent(s4, 3);
        oopCourse.addStudent(s5, 4);

        System.out.println("\n--- Course Summary ---");
        System.out.println(oopCourse);
        System.out.println("Highest-credit student in course: " + oopCourse.highestCreditStudent());
        System.out.printf("Course average GPA: %.2f%n", oopCourse.courseAverageGPA());

        System.out.println("\n--- Array Analytics ---");
        System.out.println("Highest GPA student: " + getTopStudent(roster));
        System.out.println("Honors students count: " + countHonors(roster));
        System.out.println("Total credits earned: " + totalCredits(roster));
    }
}
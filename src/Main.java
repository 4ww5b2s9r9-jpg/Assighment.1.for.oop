public class Main {
    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }
    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
    public static void main(String[] args) {
        Student s1 = new Student("Aigerim Nurlan", 1001, "Computer Science");
        Student s2 = new Student("Daniyar Sadykov", 1002, "Software Engineering");
        Student s3 = new Student("Madina Omarova", 1003, "Data Science");
        Student s4 = new Student("Timur Bekov", 1004, "Cybersecurity");
        Student s5 = new Student("Alina Kim", 1005, "Computer Science");

        s1.updateGPA(3.8);  s1.addCredits(60);
        s2.updateGPA(3.2);  s2.addCredits(45);
        s3.updateGPA(3.9);  s3.addCredits(75);
        s4.updateGPA(2.9);  s4.addCredits(30);
        s5.updateGPA(3.5);  s5.addCredits(55);

        Student[] students = {s1, s2, s3, s4, s5};
        System.out.println("=== All students ===");
        for (Student s : students) {
            System.out.println(s);
        }
        Course course = new Course("Object-Oriented Programming", "Dr. Ivanov", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(s1, 10);
        System.out.println("\n=== Course summary ===");
        System.out.println(course);
        System.out.println("\nHighest-credit student: " + course.highestCreditStudent());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("\n=== Array processing ===");
        System.out.println("Top GPA student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}
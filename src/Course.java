public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
    public Course(String courseName, String instructor, int arraySize) {
        if (arraySize <= 0) {
            throw new IllegalArgumentException("Array size must be positive");
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[arraySize];
    }
    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: student is null");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of bounds (0-" + (students.length - 1) + ")");
            return;
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0;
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
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course: ").append(courseName)
                .append(" | Instructor: ").append(instructor).append("\nStudents:\n");
        for (Student s : students) {
            if (s != null) {
                sb.append("  ").append(s).append("\n");
            }
        }
        sb.append("Average GPA: ").append(String.format("%.2f", courseAverageGPA()));
        return sb.toString();
    }
}
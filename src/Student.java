public class Student {

    public void displayDetails(String name, int age, String grade) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }

    public double calculatePercentage(int marks1, int marks2, int marks3) {
        return (marks1 + marks2 + marks3) / 3.0;
    }

    public boolean isPassed(int totalMarks) {
        return totalMarks >= 40;
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.displayDetails("Jonah", 32, "A");
        System.out.println(s.calculatePercentage(65,85,99));
        System.out.println(s.isPassed(99));
    }
}

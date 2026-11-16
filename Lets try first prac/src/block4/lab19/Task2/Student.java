package block4.lab19.Task2;


public class Student implements StudentInfo {
    String fullName;
    double averageGrade;

    public Student(String fullName, double averageGrade)
            throws EmptyStringException {

        if (fullName == null || fullName.trim().isEmpty()) {
            throw new EmptyStringException("ФИО не может быть пустым!");
        }

        this.fullName = fullName;
        this.averageGrade = averageGrade;
    }

    public String getFullName() {
        return fullName;
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    public void print() {
        System.out.println("ФИО: " + fullName);
        System.out.println("Средний балл: " + averageGrade);
    }
}


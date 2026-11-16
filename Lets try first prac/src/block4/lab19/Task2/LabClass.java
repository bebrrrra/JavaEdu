package block4.lab19.Task2;


public class LabClass {
    StudentInfo[] students = new StudentInfo[100];
    int count = 0;

    // Добавление студента
    public void add(Student student) {
        if (count == students.length) {
            System.out.println("Список заполнен!");
            return;
        }

        students[count] = student;
        count++;
    }

    public void print() {
        if (count == 0) {
            System.out.println("Список пуст!");
            return;
        }

        for (int i = 0; i < count; i++) {
            students[i].print();
            System.out.println();
        }
    }

    public void sort() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (students[j].getAverageGrade() <
                        students[j + 1].getAverageGrade()) {

                    StudentInfo temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }

    public StudentInfo search(String name)
            throws StudentNotFoundException, EmptyStringException {

        if (name == null || name.trim().isEmpty()) {
            throw new EmptyStringException("ФИО не может быть пустым!");
        }

        for (int i = 0; i < count; i++) {
            if (students[i].getFullName().equalsIgnoreCase(name.trim())) {
                return students[i];
            }
        }

        throw new StudentNotFoundException("Студент не найден!");
    }
}


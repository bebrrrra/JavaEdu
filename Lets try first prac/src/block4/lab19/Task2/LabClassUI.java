package block4.lab19.Task2;


import java.util.Scanner;

public class LabClassUI {
    Scanner scan = new Scanner(System.in);
    LabClass lab = new LabClass();

    public void start() {
        while (true) {
            System.out.println("\n1. Добавить студента");
            System.out.println("2. Показать студентов");
            System.out.println("3. Сортировать по баллу");
            System.out.println("4. Найти студента");
            System.out.println("0. Выход");

            System.out.print("Выберите действие: ");

            int choice;

            try {
                choice = Integer.parseInt(scan.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Введите ФИО: ");
                        String name = scan.nextLine();

                        System.out.print("Введите средний балл: ");
                        double grade = Double.parseDouble(scan.nextLine());

                        if (!Double.isFinite(grade) || grade < 0) {
                            System.out.println("Некорректный средний балл!");
                            break;
                        }

                        Student student = new Student(name, grade);
                        lab.add(student);

                    } catch (EmptyStringException e) {
                        System.out.println("Ошибка: " + e.getMessage());

                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка: неверный балл!");
                    }
                    break;

                case 2:
                    lab.print();
                    break;

                case 3:
                    lab.sort();
                    System.out.println("Студенты отсортированы!");
                    lab.print();
                    break;

                case 4:
                    System.out.print("Введите ФИО для поиска: ");
                    String name = scan.nextLine();

                    try {
                        StudentInfo found = lab.search(name);
                        System.out.println("Студент найден:");
                        found.print();

                    } catch (StudentNotFoundException e) {
                        System.out.println("Ошибка: " + e.getMessage());

                    } catch (EmptyStringException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Неверная команда!");
            }
        }
    }
}


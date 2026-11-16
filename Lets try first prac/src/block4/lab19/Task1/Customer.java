package block4.lab19.Task1;


public class Customer {
    String fullName;
    String inn;

    public Customer(String fullName, String inn) {
        this.fullName = fullName;
        this.inn = inn;
    }

    public void checkINN() throws InvalidINNException {
        if (inn == null || !inn.matches("\\d{12}")) {
            throw new InvalidINNException("ИНН должен содержать 12 цифр!");
        }

        int[] numbers = new int[12];

        for (int i = 0; i < 12; i++) {
            numbers[i] = inn.charAt(i) - '0';
        }

        int[] weights1 = {7, 2, 4, 10, 3, 5, 9, 4, 6, 8, 0};
        int[] weights2 = {3, 7, 2, 4, 10, 3, 5, 9, 4, 6, 8};

        int sum1 = 0;
        int sum2 = 0;

        for (int i = 0; i < 11; i++) {
            sum1 += numbers[i] * weights1[i];
            sum2 += numbers[i] * weights2[i];
        }

        int check1 = sum1 % 11 % 10;
        int check2 = sum2 % 11 % 10;

        if (check1 != numbers[10] || check2 != numbers[11]) {
            throw new InvalidINNException("Недействительный ИНН!");
        }
    }
}


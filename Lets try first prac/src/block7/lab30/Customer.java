package block7.lab30;

import java.io.Serializable;

public record Customer(String firstName, String secondName, int age, Address address)
        implements Serializable {
    public static final Customer MATURE_UNKNOWN_CUSTOMER = new Customer("", "", 18, Address.EMPTY_ADDRESS);
    public static final Customer NOT_MATURE_UNKNOWN_CUSTOMER = new Customer("", "", 0, Address.EMPTY_ADDRESS);

    public Customer {
        if (age < 0 || firstName == null || secondName == null || address == null) {
            throw new IllegalArgumentException("Проверьте данные клиента");
        }
    }

    public String getFirstName() { return firstName; }
    public String getSecondName() { return secondName; }
    public int getAge() { return age; }
    public Address getAddress() { return address; }
}

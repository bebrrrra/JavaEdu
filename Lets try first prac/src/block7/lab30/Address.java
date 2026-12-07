package block7.lab30;

import java.io.Serializable;

public record Address(String cityName, int zipCode, String streetName, int buildingNumber,
                      char buildingLetter, int apartmentNumber) implements Serializable {
    public static final Address EMPTY_ADDRESS = new Address("", 0, "", 0, ' ', 0);

    public String getCityName() { return cityName; }
    public int getZipCode() { return zipCode; }
    public String getStreetName() { return streetName; }
    public int getBuildingNumber() { return buildingNumber; }
    public char getBuildingLetter() { return buildingLetter; }
    public int getApartmentNumber() { return apartmentNumber; }
}

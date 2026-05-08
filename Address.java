package lab8;

public class Address {
    private String street;
    private int house;
    private int apartment;

    public Address(){
        this("Не известно",1, 1);
    }

    public Address(String street, int house, int apartment){
        setStreet(street);
        setHouse(house);
        setApartment(apartment);
    }

    public String getStreet(){
        return street;
    }
    public int getHouse(){
        return house;
    }
    public int getApartment(){
        return apartment;
    }

    public void setStreet(String street) {
        if (street == null || street.trim().isEmpty()) {
            System.out.println("Улица не может быть пустой. Установлено значение по умолчанию.");
            this.street = "Не указана";
            return;
        }

        String trimmedStreet = street.trim();

        if (!trimmedStreet.matches("^[а-яёА-ЯЁ\\s-]+$")) {
            System.out.println("Улица должна содержать только кириллические буквы, пробелы и дефисы. Установлено значение по умолчанию.");
            this.street = "Не указана";
            return;
        }

        this.street = trimmedStreet;
    }

    public void setHouse(int house) {
        if (house <= 0) {
            System.out.println("Номер дома не может быть отрицательным или нулевым. Установлено значение: 1");
            this.house = 1;
            return;
        }
        this.house = house;
    }

    public void setApartment(int apartment) {
        if (apartment <= 0) {
            System.out.println("Номер квартиры не может быть отрицательным или нулевым. Установлено значение: 1");
            this.apartment = 1;
            return;
        }
        this.apartment = apartment;
    }


    @Override
    public String toString() {
        return "ул." + getStreet() + ", д." + getHouse() + ", кв." + getApartment();
    }
}

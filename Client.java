package lab8;

public class Client {
    private String fullName;
    private Address address;
    private String carBrand;

    public Client(){
        this("Не известно", new Address(),"Audi");
    }

    public Client(String fullName,Address address, String carBrand){
        setFullName(fullName);
        setAddress(address);
        setCarBrand(carBrand);
    }

    public String getFullName(){
        return fullName;
    }
    public Address getAddress(){
        return address;
    }
    public String getCarBrand(){
        return carBrand;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("ФИО не может быть пустым. Установлено значение по умолчанию.");
            this.fullName = "Не указано";
            return;
        }

        String trimmedName = fullName.trim();

        if (!trimmedName.matches("^[а-яёА-ЯЁ\\s-]+$") || trimmedName.split("\\s+").length < 2) {
            System.out.println("ФИО должно содержать минимум 2 слова и только кириллические буквы. Установлено значение по умолчанию.");
            this.fullName = "Не указано";
            return;
        }

        this.fullName = trimmedName;
    }

    public void setAddress(Address address) {
        if (address == null) {
            System.out.println("Адрес не может быть пустым. Установлен адрес по умолчанию.");
            this.address = new Address("Не указана", 1, 1);
            return;
        }
        this.address = address;
    }

    public void setCarBrand(String carBrand) {
        if (carBrand == null || carBrand.trim().isEmpty()) {
            System.out.println("Марка машины не может быть пустой. Установлено значение по умолчанию: 'Не указана'");
            this.carBrand = "Не указана";
            return;
        }

        String trimmedBrand = carBrand.trim();

        if (!trimmedBrand.matches("^[a-zA-Zа-яёА-ЯЁ0-9\\s-]+$")) {
            System.out.println("Марка автомобиля содержит недопустимые символы. Установлено значение по умолчанию.");
            this.carBrand = "Не указана";
            return;
        }

        this.carBrand = trimmedBrand;
    }

    @Override
    public String toString() {
        return "Клиент пункта проката:\n" +
                "  ФИО: " + getFullName() + "\n" +
                "  Адрес: " + getAddress() + "\n" +
                "  Марка авто: " + getCarBrand();
    }
}

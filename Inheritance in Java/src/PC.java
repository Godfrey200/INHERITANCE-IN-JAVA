public class PC extends Laptops{  //multilevel inheritance
    private String Storage;
    private String Generation;
    private int YearMade;

    public PC(String name, String brand, String Manufacturer, String storage, String generation, int yearMade) {
        super(name, brand, Manufacturer);
        Storage = storage;
        Generation = generation;
        YearMade = yearMade;
    }

    public String getStorage() {
        return Storage;
    }

    public void setStorage(String storage) {
        Storage = storage;
    }

    public String getGeneration() {
        return Generation;
    }

    public void setGeneration(String generation) {
        Generation = generation;
    }

    public int getYearMade() {
        return YearMade;
    }

    public void setYearMade(int yearMade) {
        YearMade = yearMade;
    }

    @Override
    public String getBrand() {
        return super.getBrand();
    }

    @Override
    public String getManufacturer() {
        return super.getManufacturer();
    }

    @Override
    public double getPrice() {
        return super.getPrice();
    }

    @Override
    public void setPrice(double price) {
        super.setPrice(price);
    }

    @Override
    public String toString() {
        return "PC{" +
                "Name='" + getName() + '\'' +
                ", Brand='" + getBrand() + '\'' +
                ", Storage Capacity='" + getStorage() + '\'' +
                ", Manufacturer='" + getManufacturer() + '\'' +
                ", Laptop Generation='" + getGeneration() + '\'' +
                ", Year Manufactured='" + getYearMade() + '\'' +
                ", Price='" + "$ " + getPrice() + '\'' +
                '}';
    }

    @Override
    public void GetInfo() {
        System.out.println("PC Name:            " + getName());
        System.out.println("PC Brand:           " + getBrand());
        System.out.println("Storage Capacity:   " + getStorage());
        System.out.println("Manufacturer:       " + getManufacturer());
        System.out.println("Generation:         " + getGeneration());
        System.out.println("Year Manufactured:  " + getYearMade());
        System.out.println("Price of the PC:    " + "$ " + getPrice());
    }
}

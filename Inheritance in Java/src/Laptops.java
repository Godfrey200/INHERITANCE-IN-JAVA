public class Laptops extends Electronics { //Single inheritance
    private String Brand;
    protected String Manufacturer;

    public Laptops(String name, String brand, String Manufacturer) {
        super(name);
        Brand = brand;
        this.Manufacturer = Manufacturer;
    }

    public String getBrand() {
        return Brand;
    }

    public void setBrand(String brand) {
        Brand = brand;
    }

    public String getManufacturer() {
        return Manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        Manufacturer = manufacturer;
    }

    @Override
    public void setPrice(double price) {
        super.setPrice(price);
    }

    @Override
    public double getPrice() {
        return super.getPrice();
    }

    @Override
    public String toString() {
        return "Laptops{" +
                "Name='" + getName() + '\'' +
                ", Brand='" + getBrand() + '\'' +
                ", Manufacturer='" + getManufacturer() + '\'' +
                ", Laptop Price='" + "$ " + getPrice() + '\'' +
                '}';
    }

    public void GetInfo() {
        System.out.println("Laptop Name:        " + getName());
        System.out.println("Laptop Brand:       " + getBrand());
        System.out.println("Manufacturer:       " + getManufacturer());
        System.out.println("Price Of Laptop:    " + "$ " + getPrice());
    }

}
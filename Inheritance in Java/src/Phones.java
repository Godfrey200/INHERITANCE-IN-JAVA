public class Phones extends Electronics{
    protected double Price;
    private String Brand;
    private int YearMade;

    public Phones(String name, double price, String brand, int yearMade) {
        super(name);
        Price = price;
        Brand = brand;
        YearMade = yearMade;
    }

    @Override
    public String getName() {
        return super.getName();
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }

    public String getBrand() {
        return Brand;
    }

    public void setBrand(String brand) {
        Brand = brand;
    }

    public int getYearMade() {
        return YearMade;
    }

    public void setYearMade(int yearMade) {
        YearMade = yearMade;
    }

    @Override
    public String toString() {
        return "Phone {" +
                "Name='" + getName() + '\'' +
                ", Brand='" + getBrand() + '\'' +
                ", Price='" + "$ " + getPrice() + '\'' +
                ", Year Of Manufacture='" + getYearMade() + '\'' +
                '}';
    }
    public void GetInfo() {
        System.out.println("Phone Name:          " + getName());
        System.out.println("Phone Brand:         " + getBrand());
        System.out.println("Phone Price:         " + "$ " + getPrice());
        System.out.println("Year Of Manufacture: " + getYearMade());
    }

}

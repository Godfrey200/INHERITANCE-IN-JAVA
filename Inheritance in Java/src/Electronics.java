public class Electronics {
    private String Name;
    protected double Price;
    public Electronics(String name) {
        Name = name;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }

    @Override
    public String toString() {
        return "Electronics{" +
                "Name='" + Name + '\'' +
                "Price='" + "$ " + Price + '\'' +
                '}';
    }

    public void GetInfo() {
        System.out.println("Electronic Name:    " + getName());
        System.out.println("Price Of Product:   " + "$ " + getPrice());
    }
}

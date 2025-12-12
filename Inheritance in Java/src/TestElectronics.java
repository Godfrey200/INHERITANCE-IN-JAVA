public class TestElectronics {
    public static void main(String[] args) {

        Electronics electronics2 = new Electronics("Electronic Product");
        electronics2.setPrice(455);

        Laptops laptop = new Laptops(electronics2.getName(), "MacBook", "Appl.Co");
        laptop.setPrice(840);

        PC pc1 = new PC(laptop.getName(), laptop.getBrand(), laptop.Manufacturer, "560GB", "12 Generation", 2025);
        pc1.setPrice(2999);

        Phones Phone = new Phones(electronics2.getName(), electronics2.getPrice(), "iPhone", 2023);

        System.out.println(electronics2.getName());
        System.out.println(electronics2.getPrice());
        System.out.println(electronics2.getClass());
        System.out.println(electronics2.toString());
        System.out.println(" ");
        electronics2.GetInfo();
        System.out.println(" ");

        System.out.println(laptop.getName());
        System.out.println(laptop.getBrand());
        System.out.println(laptop.getPrice());
        System.out.println(laptop.getManufacturer());
        System.out.println(laptop.toString());
        System.out.println(" ");
        laptop.GetInfo();
        System.out.println(" ");

        System.out.println(pc1.getName());
        System.out.println(pc1.getBrand());
        System.out.println(pc1.getPrice());
        System.out.println(pc1.getManufacturer());
        System.out.println(pc1.getGeneration());
        System.out.println(pc1.getYearMade());
        System.out.println(pc1.toString());
        System.out.println(" ");
        pc1.GetInfo();
        System.out.println(" ");

        System.out.println(Phone.getName());
        System.out.println(Phone.getBrand());
        System.out.println(Phone.getPrice());
        System.out.println(Phone.getYearMade());
        System.out.println(Phone.toString());
        System.out.println(" ");
        Phone.GetInfo();


    }
}

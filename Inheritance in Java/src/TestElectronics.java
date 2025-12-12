public class TestElectronics {
    public static void main(String[] args) {

        Electronics electronics2 = new Electronics("Electronic Product");
        electronics2.setPrice(455);

        Laptops laptop = new Laptops(electronics2.getName(), "MacBook", "Appl.Co");
        laptop.setPrice(840);

        PC pc1 = new PC(laptop.getName(), laptop.getBrand(), laptop.Manufacturer, "560GB", "12 Generation", 2025);
        pc1.setPrice(2999);

        Phones Phone = new Phones(electronics2.getName(), electronics2.getPrice(), "iPhone", 2023);

//        electronics2.GetInfo();
//        System.out.println(" ");
//        laptop.GetInfo();
//        System.out.println(" ");
//        pc1.GetInfo();
//        System.out.println(" ");
//        Phone.GetInfo();
//
//
//        System.out.println("    ");
//        System.out.println(electronics2.toString());
//        System.out.println(" ");
//        System.out.println(laptop.toString());
//        System.out.println(" ");
//        System.out.println(pc1.toString());
//        System.out.println(" ");
//        System.out.println(Phone.toString());
//        System.out.println(" ");


//        Electronics e1 = new Phones("Google Pixel 12", 580, "Google", 2025);
//        Laptops l1 = new Laptops("Computer1", "Lenovo","China");
//        System.out.println(l1.getName());
//        System.out.println(l1.getBrand());
//        System.out.println(l1.getManufacturer());
//        System.out.println("    ");
//
//        PC pc1 = new PC("Hp", "Toshiba", l1.Manufacturer, "520GB", "11 generation", 2024);
//        System.out.println(pc1.getName());
//        System.out.println("    ");
//
//        Phones p1 = new Phones("iPhone 16", 590, "Iphone", 2025);
//        p1.GetInfo();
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

class PcExecutor {

    public static void main(String[] args) {

        Pc pc1 = new Pc(1, "Dell", "Intel i5", 16, 512, "Windows 11", 65000, "Laptop",
                new Hardware(101, "Dell MB", "Intel UHD", "65W", "Slim", "Fan", "Dell Keyboard", "Dell Mouse"));

        Pc pc2 = new Pc(2, "HP", "Intel i7", 16, 1024, "Windows 11", 85000, "Laptop",
                new Hardware(102, "HP MB", "Nvidia GTX", "90W", "Slim", "Fan", "HP Keyboard", "HP Mouse"));

        Pc pc3 = new Pc(3, "Lenovo", "Intel i5", 8, 512, "Windows 10", 55000, "Desktop",
                new Hardware(103, "Lenovo MB", "Intel HD", "450W", "Tower", "Fan", "Lenovo Keyboard", "Lenovo Mouse"));

        Pc pc4 = new Pc(4, "Apple", "M1", 16, 512, "macOS", 120000, "Laptop",
                new Hardware(104, "Apple MB", "Integrated", "70W", "Aluminium", "Fan", "Magic Keyboard", "Magic Mouse"));

        Pc pc5 = new Pc(5, "Asus", "Intel i7", 16, 1024, "Windows 11", 90000, "Laptop",
                new Hardware(105, "Asus MB", "RTX 3050", "120W", "Gaming", "Liquid", "RGB Keyboard", "Gaming Mouse"));

        pc1.getHardwareDetails();
        pc2.getHardwareDetails();
        pc3.getHardwareDetails();
        pc4.getHardwareDetails();
        pc5.getHardwareDetails();
    }
}
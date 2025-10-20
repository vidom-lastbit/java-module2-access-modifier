public class App {
    public static void main(String[] args) throws Exception {
        Circle c1 = new Circle();
        System.out.println("Thông tin hình tròn C1:");
        System.out.println("- Bán kính: " + c1.getRadius());
        System.out.println("- Diện tích: " + c1.getArea());
        System.out.println("--------------------");
        Circle c2 = new Circle(5.0);
        System.out.println("Thông tin hình tròn C2:");
        System.out.println("- Bán kính: " + c2.getRadius());
        System.out.println("- Diện tích: " + c2.getArea());
    }
}

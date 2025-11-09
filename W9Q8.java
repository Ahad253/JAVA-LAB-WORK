public class Q8 {
    public static abstract class Appliance{
        String brand;
        String power;
        void turnon(){
            System.out.println("Always or Sometimes...");
        }
        void turnoff(){
            System.out.println("frequently or Sometimes....");
        }
    }
    public static class Washingmachine extends Appliance{
        void turnon(){
            System.out.println("turnOn and turnOff duration of Washing machine :  ");
            System.out.println("Sometimes for washing clothes....");
    }
        void turnoff(){
            System.out.println("frequently...");
        }
    }
    public static class Refrigerator extends Appliance {
        void turnon(){
            System.out.println("turnOn and turnOff duration of Refrigerator : ");
            System.out.println("Always...");
    }
        void turnoff(){
            System.out.println("Sometimes....");
        }
    }
    public static void main(String[] args) {
        Washingmachine w = new Washingmachine();
        w.turnon();
        w.turnoff();
        Refrigerator r = new Refrigerator();
        r.turnon();
        r.turnoff();
    }
}

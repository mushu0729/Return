public class PWR {
    public static void SimpleInterest(double p, double t, double r){
        System.out.println("Simple Interest = "+((p*t*r)/100));
    }
    public static void main(String[] args) {
        SimpleInterest(5000, 5, 2);
    }
}

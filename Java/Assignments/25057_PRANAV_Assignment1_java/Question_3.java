class SI{
    public static void main(String[] args) {
        double p = 1000, r = 5, t = 2;
        double si = (p * r * t) / 100;
        double amount = p + si;

        System.out.println("Simple Interest = " + si);
        System.out.println("Total Amount = " + amount);
    }
}

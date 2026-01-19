public class FractionDriver {
    //arrow means the Fraction driver is using Fraction class
    public static void main(String[] args) {
        Fraction a = new Fraction();
        Fraction b = new Fraction(1,2);
        Fraction c = new Fraction("6/7");
        Fraction d = new Fraction(c);
        
        System.out.println(Fraction.subtract(b, c));
        
        //toString method automatically applies to all
        System.out.println("a: " + a); //if no toString method, prints out reference
        System.out.println("b: " + b);
        System.out.println("c: " + c); //could be a trap on test so don't forget toString method
        System.out.println("d: " + d);
        System.out.println("d as a decimal: " + d.toDouble());
    }
}
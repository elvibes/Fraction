public class Fraction {
    
    //instance variables
    //private-->
    //to force users of this class to go through predefined methods that include error checking

    private int numerator; //need to make it private to protect code
    private int denominator; //must make sure denominator cannot be 0
    
    //constructors--------------------------------------------------------------
    //can have the same name as long as they have different parameter
    public Fraction() { //name must be the same as class
        numerator = (int)(Math.random()*9+1);
        denominator = (int)(Math.random()*9+1);
    }
    
    public Fraction(int n, int d) { 
        this.numerator = n; //this --> to point to a specific variable
        this.setDenom(d);
    }
    
    public Fraction(String s) {
        int b = s.indexOf("/");
        String c = s.substring(0, b);
        String d = s.substring(b+1, s.length());
        
        int n = Integer.parseInt(c);
        int den = Integer.parseInt(d);
        
        numerator = n;
        this.setDenom(den);
    }
    
    public Fraction(Fraction f) { //could call using Fraction f = new Fraction(...)
        //purpose is to avoid aliases
        //don't need to error check because it goes through the other constructors
        this.numerator = f.numerator; //able to access because inside the same class
        this.denominator = f.denominator;
        
        //only need "this" if constructor parameter has same name as instance variables
        
    }
    
    //accessor methods--------------------------------------------------------------
    //non static
    //public methods that return the values of the instance values
    //if you call them from driver class, they must be public
    public int getNum() {
        return numerator;
    }
    
    public int getDenom() {
        return denominator;
    }
    
    public String toString() {
        //fractions can get printed
        //toString is built in method
        return numerator + "/" + denominator;
    }
    
    public double toDouble() {
        return ((double) numerator)/denominator;
    }
    
    public boolean equal(Fraction f) {
        return this.numerator == f.numerator && this.denominator == f.denominator;
    }
    
    //mutator methods----------------------------------------------------------------
    //public methods that operate on the state of the variables themselves
    //immutable objects do not have these methods
    public void reduce() {
        int GCF = GCF(numerator, denominator);
        numerator = numerator/GCF;
        denominator = denominator/GCF;
    }
    
    public void setNum(int n) {
        numerator = n;
    }
    
    public void setDenom(int d) {
        if (d != 0) {
            denominator = d;
        } else {
            denominator = 1;
            System.out.println("Error: denominator cannot be zero");
        }
    }
    

    //static methods-------------------------------------------------------------------
    //refers to class, not object
    //cannot use "this"
    //it is like Math class
    //do not act on an individual fraction but are tools for using fractions
    public static Fraction multiply (Fraction a, Fraction b) {
        int newNum = a.numerator * b.numerator;
        int newDen = a.denominator * b.denominator;
        Fraction c = new Fraction(newNum, newDen);
        c.reduce();
        return c;
    }
    
    public static Fraction divide (Fraction a, Fraction b) {
        if (b.toDouble() == 0) {
            System.out.println("Shame on you for dividing by 0!");
            return null;
        }
        int newNum = a.numerator * b.denominator;
        int newDen = a.denominator * b.numerator;
        Fraction c = new Fraction(newNum, newDen);
        c.reduce();
        return c;
    }
    
    public static Fraction add (Fraction a, Fraction b) {
        int newNum = a.numerator * b.denominator + a.denominator * b.numerator;
        int newDen = a.denominator * b.denominator;
        Fraction c = new Fraction(newNum, newDen);
        c.reduce();
        return c;
    }
    
    public static Fraction subtract (Fraction a, Fraction b) {
        int newNum = a.numerator * b.denominator - a.denominator * b.numerator;
        int newDen = a.denominator * b.denominator;
        Fraction c = new Fraction(newNum, newDen);
        c.reduce();
        return c;
    }
    
    //helper methods-----------------------------------------------------------------
    //private methods that help the mutators, 
    //but do not need to be directly accessed by things outside of the Fraction object
    private int GCF (int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (a != b) {
            if (a > b) {
                a = a - b;
            } else {
                b = b - a;
            }
        }
        return a;
    }
    

    
    
    
}
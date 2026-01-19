public class EstimatePi {
    public static void main(String[] args) {
        Fraction MILU = new Fraction(355, 113);
        final double EPSILON = Math.abs(Math.PI - MILU.toDouble());
        
        Fraction initial = new Fraction(1, 1);
        
        while (Math.abs(Math.PI - initial.toDouble()) >= EPSILON) {
            if (initial.toDouble() < Math.PI) {
                initial.setNum(initial.getNum()+1);
            } else {
                initial.setDenom(initial.getDenom()+1);
            }
        }

        System.out.println("Next closest fraction to PI: " + initial);
        
    }
}
import functions.*;

public class Main {
    public static void main(String[] args) {

        double[] data = {0.0, 1.1, 2.0, 3.0, 4.0, 5.0};
        LinkedListTabulatedFunction test1 = new LinkedListTabulatedFunction(0, 6, data);

        ArrayTabulatedFunction test2 = new ArrayTabulatedFunction(0, 6, data);


        boolean s = true;
        try {
            for(int i = 0; i < data.length && s; ++i) {
            if(test1.getPointX(i) != test2.getPointX(i) || test1.getPointY(i) != test2.getPointY(i)) {
                s = false;
            }
        }
        if(s) {
            System.out.println("Eq");
        }
        else {
            System.err.println("Not Eq");
        }
        } catch (Exception e) {
        }
        
    }
}
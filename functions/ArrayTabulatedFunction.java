package functions;

public class ArrayTabulatedFunction implements TabulatedFunction{

    private FunctionPoint[] points;
    private int size;

    public ArrayTabulatedFunction(double leftX, double rightX, int pointsCount) {
       points = new FunctionPoint[pointsCount];

       double step = (rightX - leftX) / (pointsCount - 1);

       for (int i = 0; i < pointsCount; ++i) {
            points[i] = new FunctionPoint(leftX + i*step, 0);
       }
       size = pointsCount;
    }
    
    public ArrayTabulatedFunction(double leftX, double rightX, double[] values) {
        points = new FunctionPoint[values.length];

        double step = (rightX - leftX) / (values.length - 1);

        for(int i = 0; i < values.length; ++i) {
            points[i] = new FunctionPoint(leftX + i*step, values[i]);
        }
        size = values.length;
    }

    @Override
    public double getLeftDomainBorder() {
        return points[0].getX();
    }

    @Override
    public double getRightDomainBorder() {
        return points[size - 1].getX();
    }

    @Override
    public double getFunctionValue(double x) {

        for(int i = 0; i < size; ++i) {
        if(x == points[i].getX()) {
            return points[i].getY();
            }
        }

        for(int i = 1; i < size; ++i) {
            if(x == points[i-1].getX()) {
                return points[i-1].getY();
            }
            if(points[i-1].getX() < x && points[i].getX() > x) {
                double x1 = points[i-1].getX();
                double x2 = points[i].getX();
                double y1 = points[i-1].getY();
                double y2 = points[i].getY();
                return (y1 + (y2 - y1) * (x - x1) / (x2 - x1));
            }
        }

        return Double.NaN;
    }

    @Override
    public int getPointsCount() {
        return size;
    }

    @Override
    public FunctionPoint getPoint(int index) throws Exception {
        if(index < size && index >= 0) {
            FunctionPoint safePoint = new FunctionPoint(points[index]);
            return safePoint;
        }
        else {
            throw new FunctionPointIndexOutOfBoundsException("index out of bounds");
        }
    }

    @Override
    public void setPoint(int index, FunctionPoint point) throws Exception {

        if(index > size - 1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of bounds");
        }
        if(!(point.getX() > points[index + 1].getX() || point.getX() < points[index - 1].getX())) {
            points[index] = point;
        }

        else {
            throw new InappropriateFunctionPointException("x out of bounds");
        }
    }

    @Override
    public double getPointX(int index) throws Exception {
        if(index < size && index >= 0) {
            return points[index].getX();
        }
        else{
            throw new FunctionPointIndexOutOfBoundsException("index out of bounds");
        }
    }

    @Override
    public void setPointX(int index, double x) throws Exception{

        if(index > size - 1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of bounds");
        }

        if(x >= points[index-1].getX() && x <= points[index + 1].getX()) {
            points[index].setX(x);
        }
        else {
            throw new InappropriateFunctionPointException("x out of bounds");
        }
    }

    @Override
    public double getPointY(int index) throws Exception {
        if(index < size && index >= 0) {
            return points[index].getY();
        }
        else {
            throw new FunctionPointIndexOutOfBoundsException("index out of range");
        }
    }

    @Override
    public void setPointY(int index, double y) throws Exception {
        if (index > size - 1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of range");
        }
        points[index].setY(y);
    }

    @Override
    public void deletePoint(int index) {
        if (index > size - 1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of range");
        }
        System.arraycopy(points, index + 1, points, index, size - index - 1);
        points[--size] = null;
    }

    @Override
    public void addPoint(FunctionPoint point) {

        int index = 0;
        while(index < size && points[index].getX() < point.getX()) {
            ++index;
        }

        if(size + 1 > points.length) {
            FunctionPoint[] updateArray = new FunctionPoint[size + 15];
            System.arraycopy(points, 0, updateArray, 0, size);
            points = updateArray;
        }

        if(index < size) {
            System.arraycopy(points, index, points, index + 1, size - index);
            points[index] = point;
            ++size;
        }

        if (index >= size) {
            points[index] = point;
            ++size;
        }
        
    }
}
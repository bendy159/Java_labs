package functions;

public interface TabulatedFunction {
    double getLeftDomainBorder();
    double getRightDomainBorder();
    double getFunctionValue(double x);
    int getPointsCount();
    FunctionPoint getPoint(int index) throws Exception;
    void setPoint(int index, FunctionPoint point) throws Exception;
    double getPointX(int index) throws Exception;
    void setPointX(int index, double x) throws Exception;
    double getPointY(int index) throws Exception;
    void setPointY(int index, double y) throws Exception;
    void deletePoint(int index) throws Exception;
    void addPoint(FunctionPoint point) throws Exception;
}
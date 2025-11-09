package functions;

public class LinkedListTabulatedFunction implements TabulatedFunction{
    public static class FunctionNode {
        private FunctionPoint node;
        private FunctionNode prev;
        private FunctionNode next;

        public FunctionNode(FunctionPoint point) {
            node = point;
        }
        public FunctionPoint getPoint() {
            return node;
        }
        public void setPoint(FunctionPoint new_point) {
            node = new_point;
        }
    }

    private FunctionNode head = new FunctionNode(null);
    private int size;
    private FunctionNode last_node;
    private int last_index = 0;

    public LinkedListTabulatedFunction() {
        head.next = head;
        head.prev = head;
        size = 0;
    }

    public FunctionNode FunctionNodeaddNodeToTail() {
        FunctionNode data = new FunctionNode(null);
        head.prev.next = data;
        data.prev = head.prev;
        head.prev = data;
        data.next = head;
        ++size;
        return data;
    }

    public LinkedListTabulatedFunction(double leftX, double rightX, int pointsCount) {
        if(leftX >= rightX || pointsCount < 2) {
            throw new IllegalArgumentException("left border >= right border");
        }
        
        head.next = head;
        head.prev = head;

        double step = (rightX - leftX) / (pointsCount - 1);

        for(int i = 0; i < pointsCount; ++i) {
            FunctionNodeaddNodeToTail().node = new FunctionPoint(leftX + i*step, 0);
        }
        last_node = head.next;
    }

    public LinkedListTabulatedFunction(double leftX, double rightX, double[] values) {
        
        if(leftX >= rightX || values.length < 2) {
            throw new IllegalArgumentException("left border >= right border");
        }
        
        head.next = head;
        head.prev = head;

        double step = (rightX - leftX) / (values.length - 1);

        for(int i = 0; i < values.length; ++i) {
            FunctionNodeaddNodeToTail().node = new FunctionPoint(leftX + i*step, values[i]);
        }
        last_node = head.next;
    }

    public FunctionNode FunctionNodegetNodeByIndex(int index) throws Exception {
        if(index > size-1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of borders");
        }
        FunctionNode temp = head.next;
        for(int i = 0; i < index; ++i) {
            temp = temp.next;
        }
        last_node = temp;
        last_index = index;
        return temp;
    }

    public FunctionNode FunctionNodeaddNodeByIndex(int index) {
        if(index > size) {
            throw new FunctionPointIndexOutOfBoundsException("index out of borders");
        }

        if(Math.abs(last_index - index) < index) {
            if(last_index - index > 0) {
                for(int i = 0; i < last_index - index; ++i) {
                    last_node = last_node.prev;
                }
                FunctionNode data = new FunctionNode(null);
                last_node.prev.next = data;
                data.prev = last_node.prev;
                last_node.prev = data;
                data.next = last_node;


                last_index = index;
                ++size;
                return data;
            }
            else {
                for(int i = 0; i < index - last_index; ++i) {
                    last_node = last_node.next;
                }
                FunctionNode data = new FunctionNode(null);
                last_node.prev.next = data;
                data.prev = last_node.prev;
                last_node.prev = data;
                data.next = last_node;

                last_index = index;
                ++size;
                return data;
            }
        }
        else {
            if(index <= size - index) {
                FunctionNode temp = head.next;
                for(int i = 0; i < index; ++i) {
                    temp = temp.next;
                }

                FunctionNode data = new FunctionNode(null);
                temp.prev.next = data;
                data.prev = temp.prev;
                temp.prev = data;
                data.next = temp;

                ++size;
                return data;
            }

            else {
                FunctionNode temp = head.prev;
                for(int i = 0; i < size - index; ++i) {
                    temp = temp.prev;
                }

                FunctionNode data = new FunctionNode(null);
                temp.prev.next = data;
                data.prev = temp.prev;
                temp.prev = data;
                data.next = temp;

                ++size;
                return data;
            }
        }
    }


    public FunctionNode FunctionNodedeleteNodeByIndex(int index) {
        if(index > size - 1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of borders");
        }

        FunctionNode temp = head.next;
        for(int i = 0; i < index; ++i) {
            temp = temp.next;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
        --size;
        return temp;
    }

    public void printlist() {
        FunctionNode temp = head.next;
        for(int i = 0; i < size; ++i) {
            System.out.print(temp.node.getX() + " ");
            System.out.println(temp.node.getY());
            System.err.println();
            temp = temp.next;
        }
    }

     
    public int getPointsCount() {
        return size;
    }

     
    public double getLeftDomainBorder() {
        return head.next.node.getX();
    }

     
    public double getRightDomainBorder() {
        return head.prev.node.getX();
    }

     
    public double getFunctionValue(double x) {
        FunctionNode temp = head.next;
        for(int i = 0; i < size; ++i) {
            if(x == temp.node.getX()) {
                return temp.node.getY();
                }
            temp = temp.next;
        }

        temp = head.next.next;
        for(int i = 1; i < size; ++i) {
            if(x == temp.prev.node.getX()) {
                return temp.prev.node.getY();
            }
            if(temp.prev.node.getX() < x && temp.node.getX() > x) {
                double x1 = temp.prev.node.getX();
                double x2 = temp.node.getX();
                double y1 = temp.prev.node.getY();
                double y2 = temp.node.getY();
                return (y1 + (y2 - y1) * (x - x1) / (x2 - x1));
            }
        }

        return Double.NaN;
    }

     
    public FunctionPoint getPoint(int index) throws Exception {
        if(index < size && index >= 0) {
            FunctionNode result = FunctionNodegetNodeByIndex(index);
            return new FunctionPoint(result.node);
        }
        else {
            throw new FunctionPointIndexOutOfBoundsException("index out of bounds");
        }
    }

     
    public void setPoint(int index, FunctionPoint point) throws Exception{
        if(index > size - 1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of bounds");
        }
        FunctionNode temp = FunctionNodegetNodeByIndex(index);
        if(!(point.getX() > temp.next.node.getX() || point.getX() < temp.prev.node.getX())) {
            temp.node = point;
        }

        else {
            throw new InappropriateFunctionPointException("x out of bounds");
        }
    }

     
    public double getPointX(int index) throws Exception {
        if(index < size && index >= 0) {
            return FunctionNodegetNodeByIndex(index).node.getX();
        }
        else{
            throw new FunctionPointIndexOutOfBoundsException("index out of bounds");
        }
    }

     
    public void setPointX(int index, double x) throws Exception {
        if(index > size - 1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of bounds");
        }
        FunctionNode temp = FunctionNodegetNodeByIndex(index);
        if(x >= temp.prev.node.getX() && x <= temp.next.node.getX()) {
            temp.node.setX(x);
        }
        else {
            throw new InappropriateFunctionPointException("x out of bounds");
        }
    }

     
    public double getPointY(int index) throws Exception {
        if(index < size && index >= 0) {
            return FunctionNodegetNodeByIndex(index).node.getY();
        }
        else {
            throw new FunctionPointIndexOutOfBoundsException("index out of range");
        }
    }

     
    public void setPointY(int index, double y) throws Exception {
        if (index > size - 1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of range");
        }
        FunctionNodegetNodeByIndex(index).node.setY(y);
    }

     
    public void deletePoint(int index) {
        if (index > size - 1) {
            throw new FunctionPointIndexOutOfBoundsException("index out of range");
        }
        FunctionNodedeleteNodeByIndex(index);
    }

    public void addPoint(FunctionPoint point) throws Exception {

        int index = 0;
        FunctionNode temp = head.next;

        while(index < size && temp.node.getX() < point.getX()) {
            ++index;
            temp = temp.next;
        }

        if(index == size) {
            FunctionNodeaddNodeToTail().node = new FunctionPoint(point);
        }
        else {
            FunctionNodeaddNodeByIndex(index).node = new FunctionPoint(point);
        }
    }
}
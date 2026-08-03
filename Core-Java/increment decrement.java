    class IncrementDecrement {
        public static void main(String[]args) {
        int a=20,b=5,c=15,x,y,z;
        x = a++ + b++ + ++c;
        y = a++ + ++b + c++;
        z = ++c + ++a + b++;
        x = y++ + ++z;
            System.out.println("x: " + x);
            System.out.println("y: " + y);
            System.out.println("z: " + z);
        }
    }
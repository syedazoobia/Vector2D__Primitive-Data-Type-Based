public class Run {
    public void run(){
        Vector_2D v1 = new Vector_2D(2,7);
        Vector_2D v2 = new Vector_2D(23,5);

        System.out.println("v1: "+v1);
        System.out.println("v2: "+v2);
        System.out.println("ADDITION: "+ v1.add(v2));
        System.out.println("SUBTRACTION: "+v1.sub(v2) );
        System.out.println("DOT PRODUCT: "+ v1.dot_product(v2));
        System.out.println("CROSS PRODUCT: "+v1.cross_product(v2));
        System.out.println("MAGNITUDE: " + v1.magnitude());
        System.out.println("NORMALIZE: "+ v2.normalize());
    }
}

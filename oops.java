import java.util.*;

class oops {
    int productId;
    String proName;
    float price;

    public static void main(String[] args) {
        oops s = new oops();

        s.productId = 1000;
        s.proName = "shirttt";
        s.price = 3000;

        System.out.println(s.productId);
        System.out.println(s.proName);
        System.out.println(s.price);
        
        oops s2=new oops();
        oops s3=null;
    }
}
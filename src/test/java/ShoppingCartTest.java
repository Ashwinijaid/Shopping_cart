import model.*;
import service.*;
import java.util.*;
public class ShoppingCartTest{
    public static void main(String[]args){
        ShoppingCartService s=new ShoppingCartService();
        Client ind=new IndividualClient("I1","A","B");
        double t1=s.calculateTotal(ind,Arrays.asList(
            new CartItem(ProductType.HIGH_END_PHONE,1),
            new CartItem(ProductType.MID_RANGE_PHONE,1)
        ));
        System.out.println("Individual Total="+t1);
    }
}
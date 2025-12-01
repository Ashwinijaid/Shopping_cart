import model.*;
import service.*;
import java.util.*;
public class App{
    public static void main(String[]args){
        Client c=new ProfessionalClient("P1","Capco","VAT1",12000000);
        ShoppingCartService s=new ShoppingCartService();
        double total=s.calculateTotal(c,Arrays.asList(
            new CartItem(ProductType.HIGH_END_PHONE,2),
            new CartItem(ProductType.LAPTOP,1)
        ));
        System.out.println("Total="+total);
    }
}
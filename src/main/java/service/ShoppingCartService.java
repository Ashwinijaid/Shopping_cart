package service;
import model.*;
import java.util.*;
public class ShoppingCartService{
    private final PriceResolver resolver=new PriceResolver();
    public double calculateTotal(Client c,List<CartItem> items){
        return items.stream()
            .mapToDouble(i->resolver.resolvePrice(c,i.getProductType())*i.getQuantity())
            .sum();
    }
}
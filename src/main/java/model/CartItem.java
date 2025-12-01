package model;
public class CartItem{
    private final ProductType type;
    private final int qty;
    public CartItem(ProductType t,int q){ this.type=t; this.qty=q; }
    public ProductType getProductType(){ return type; }
    public int getQuantity(){ return qty; }
}
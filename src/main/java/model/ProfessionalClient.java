package model;
public class ProfessionalClient extends Client{
    private final String companyName,vatNumber;
    private final double annualRevenue;
    public ProfessionalClient(String id,String c,String v,double r){
        super(id); this.companyName=c; this.vatNumber=v; this.annualRevenue=r;
    }
    public double getAnnualRevenue(){ return annualRevenue; }
    @Override public boolean isProfessional(){ return true; }
}
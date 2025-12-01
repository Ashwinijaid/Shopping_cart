package model;
public class IndividualClient extends Client{
    private final String firstName,lastName;
    public IndividualClient(String id,String f,String l){
        super(id); this.firstName=f; this.lastName=l;
    }
    @Override public boolean isProfessional(){ return false; }
}
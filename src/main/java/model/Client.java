package model;
public abstract class Client {
    private final String clientId;
    public Client(String clientId){ this.clientId=clientId; }
    public String getClientId(){ return clientId; }
    public abstract boolean isProfessional();
}
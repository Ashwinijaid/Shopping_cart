package service;
import model.*;
public class PriceResolver{
    public double resolvePrice(Client client, ProductType type){
        if(!client.isProfessional()){
            switch(type){
                case HIGH_END_PHONE: return 800;
                case MID_RANGE_PHONE: return 1150;
                case LAPTOP: return 1200;
            }
        }
        ProfessionalClient p=(ProfessionalClient)client;
        if(p.getAnnualRevenue()>10_000_000){
            switch(type){
                case HIGH_END_PHONE: return 800;
                case MID_RANGE_PHONE: return 1500;
                case LAPTOP: return 1200;
            }
        } else {
            switch(type){
                case HIGH_END_PHONE: return 1000;
                case MID_RANGE_PHONE: return 550;
                case LAPTOP: return 900;
            }
        }
        throw new IllegalArgumentException("Invalid");
    }
}
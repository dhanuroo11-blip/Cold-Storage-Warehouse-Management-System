package entity;
import java.util.*;
public class StorageRack {
    private String rackId;
    private int maxCrates;
    private PriorityQueue<Crate> crates;
    private double totalRackRevenue;
    public StorageRack(String rackId,int maxCrates){
        this.rackId=rackId;
        this.maxCrates=maxCrates;
        this.crates=new PriorityQueue<>();
        this.totalRackRevenue=0.0;
    }
    public boolean hasSpace(){
        return crates.size()<maxCrates;
    }
    public int getAvailableSlots(){
        return maxCrates-crates.size();
    }
    public void addCrate(Crate c){
        if(hasSpace()){
            crates.add(c);
            System.out.println("Crate added to "+rackId);
        }else{
            System.out.println("Rack id full!");
        }
    }
    public PriorityQueue<Crate> getCrates(){
        return crates;
    }
    public void addRevenue(double amount){
        totalRackRevenue+=amount;
    }
    public String getRackId(){
        return rackId;
    }
    public int getMaxCrates(){
        return maxCrates;
    }
    public double getTotalRackRevenue(){
        return totalRackRevenue;
    }
    
}
package entity;

public class Crate implements Comparable<Crate> {
    private int crateId;
    private String itemName;
    private int quantity;
    private int daysUntilExpiry;
    private double unitPrice;
    private String status;

    public Crate(int crateId, String itemName, int quantity, int daysUntilExpiry, double unitPrice){
    this.crateId=crateId;
    this.itemName=itemName;
    this.quantity=quantity;
    this.daysUntilExpiry=daysUntilExpiry;
    this.unitPrice=unitPrice;
    this.status="STORED";
}
public int getcrateId(){
    return crateId;
}
public String getitemName(){
    return itemName;
}
public int getquantity(){
    return quantity;
}
public int getdaysUntilExpiry(){
    return daysUntilExpiry;
}
public double getUnitPrice(){
    return unitPrice;
}
public String getstatus(){
    return status;
}
public void setQuantity(int quantity){
    this.quantity=quantity;
}
public void decrementExpiryDay(){
    daysUntilExpiry--;
}
public void setStatus(String status){
    this.status=status;
}
@Override 
public int compareTo(Crate other){
    if(this.daysUntilExpiry<other.daysUntilExpiry){
        return -1;
    }
    else if(this.daysUntilExpiry>other.daysUntilExpiry){
        return 1;
    }
    if(this.crateId<other.crateId){
        return -1;
    }
    else if(this.crateId>other.crateId){
        return 1;
    }
    return 0;
}
@Override 
public String toString(){
    return "Crate ID: " + crateId +
       ", Item Name: " + itemName +
       ", Quantity: " + quantity +
       ", Expiry Days: " + daysUntilExpiry +
       ", Unit Price: " + unitPrice +
       ", Status: " + status;
}
}

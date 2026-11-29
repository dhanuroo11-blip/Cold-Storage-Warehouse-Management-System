package entity;
public class StoreOrder{
    private int orderId;
    private String shopName;
    private String requestItem;
    private int requestedQuantity;
    private int fullfilledQuantity;
    private double totalBill;
    private String orderStatus;
    public StoreOrder(int orderId,String shopName,String requestItem,int requestedQuantity){
        this.orderId=orderId;
        this.shopName=shopName;
        this.requestItem=requestItem;
        this.requestedQuantity=requestedQuantity;
        this.fullfilledQuantity=0;
        this.totalBill=0.0;
        this.orderStatus="PENDING";
    }
    public int getOrderId(){
        return orderId;
    }
    public String getShopName(){
        return shopName;
    }
    public String getRequestItem(){
        return requestItem;
    }
    public int getRequestedQuantity(){
        return requestedQuantity;
    }
    public int getFullfilledQuantity(){
        return fullfilledQuantity;
    } 
    public double getTotalBill(){
        return totalBill;
    }
    public String getOrderStatus(){
        return orderStatus;
    }
    public void setfullfilledQuantity(int fullfilledQuantity){
        this.fullfilledQuantity=fullfilledQuantity;
    }
    public void setTotalBill(double totalBill){
        this.totalBill=totalBill;
    }
    public void setOrderStatus(String orderStatus){
        this.orderStatus=orderStatus;
    }
    @Override 
    public String toString(){
       return "Order ID: "+orderId+"\nShop Name: "+shopName +"\nRequested Item: " + requestItem +"\nRequested Quantity: "+requestedQuantity+"\nFulfilled Quantity: "+fullfilledQuantity+"\nTotal ill: "+totalBill+"\nOrder Status: "+orderStatus;
    }

}
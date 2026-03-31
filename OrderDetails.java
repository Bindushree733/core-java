class OrderDetails {

    private int orderId;
    private String productName;
    private double price;
    private int quantity;
    private String orderDate;
    private String deliveryDate;
    private String status;

   
    public void setOrderId(int orderId){
        this.orderId = orderId;
    }

    public void setProductName(String productName){
        this.productName = productName;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public void setOrderDate(String orderDate){
        this.orderDate = orderDate;
    }

    public void setDeliveryDate(String deliveryDate){
        this.deliveryDate = deliveryDate;
    }

    public void setStatus(String status){
        this.status = status;
    }

   
    public int getOrderId(){
        return orderId;
    }

    public String getProductName(){
        return productName;
    }

    public double getPrice(){
        return price;
    }

    public int getQuantity(){
        return quantity;
    }

    public String getOrderDate(){
        return orderDate;
    }

    public String getDeliveryDate(){
        return deliveryDate;
    }

    public String getStatus(){
        return status;
    }
}
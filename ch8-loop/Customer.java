public class Customer {
    private int customerId;
    private String customerName;
    private boolean customerGender;
    public  Customer (){
        this.customerId = 101;
        this.customerName = "Somchai jaidee";
        this.customerGender = true;
    }
    public Customer(int cid){
        this.customerId = cid;
    }
    
    public int getCustomerId(){
        showDetail();
        return customerId;
    }

    public void setCustomerId(int customerId){
        this.customerId = customerId;
    }
    private void showDetail(){
        IO.println("customer");
        IO.println("Customer ID :"+this.customerId);
        IO.println("customerName :"+this.customerName);
        if(this.customerGender == true){
            IO.println("customer gender id male");
        }else {
            IO.println("customer gender id female");
        }
    }
    public void displayDetail(){
        showDetail();
    }
}
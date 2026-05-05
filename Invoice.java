public class Invoice implements Payable{
    //atribut
    String productName;
    int quantity;
    int pricePerItem;

    //constructor
    public Invoice(String productName, int quantity, int pricePerItem){
        this.productName = productName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    @Override
    public int getPayableAmount(){
        return this.quantity * this.pricePerItem;
    }

    //method untuk menampilkan invoice
    public String getInvoice(){
        return "Name : " + this.productName + "\nQuantity : " + this.quantity + "\nPrice : " + this.pricePerItem;
    }
}
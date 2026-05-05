public class Employee implements Payable{
    //atribute
    private int registrationNumber;
    private String name;
    private int salaryPerMonth;
    Invoice[] invoices;


    public void setInvoices(Invoice[] invoices){
        this.invoices = invoices;
    }

    //constructor
    public Employee(int registrationNumber, String name, int salaryPerMonth){
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
    }

    @Override
    public int getPayableAmount(){
        int totalInvoices =0;
        for(Invoice invoice : invoices){
            totalInvoices+= invoice.getPayableAmount();
        }
        return this.salaryPerMonth-totalInvoices;
    }

    public int getTotalInvoice(){
        int totalInvoices =0;
        for(Invoice invoice : invoices){
            totalInvoices += invoice.getPayableAmount();
        }
        return totalInvoices;
    }

    //method untuk menampilkan semua
    public void showEmployee(){
        System.out.println("===========================================");
        System.out.println("Name : " + this.name + "\nRegistration number : " + this.registrationNumber + "\nSalary per month : " + this.salaryPerMonth);
        System.out.println("-------------------------------------------");
        System.out.println("Daftar invoice :");
        for(Invoice invoice : invoices){
            System.out.println(invoice.getInvoice());
        }
        System.out.println("-------------------------------------------");
        System.out.println("Total invoice : " + this.getTotalInvoice());
        System.out.println("===========================================");
        System.out.println("Total gaji karyawan(dipotong invoice) :" + this.getPayableAmount());
        System.out.println("===========================================");
    }
}
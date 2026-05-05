import java.util.List;
import java.util.ArrayList;

public class Program{
    public static void main(String[] args){

        List<Employee> ls = new ArrayList<>();
        
        ls.add(new Employee(123, "Farel", 2000000));
        Invoice invoice1 = new Invoice(null, 0, 0);
        Invoice invoice2 = new Invoice(null, 0, 0);

        ls.get(0).setInvoices(new Invoice[] {
            new Invoice("buku",2,10000), new Invoice("makan",100,15000)
        });

        ls.get(0).showEmployee();
    }
}
import java.time.LocalDate;
public class Employee extends Person{
    protected String office;
    protected double salary;
    protected LocalDate dateHired;

    public Employee(String name, String address, String phoneNumber,
                   String email, String office, double salary, LocalDate dateHired ){
        super(name,address,phoneNumber, email);
        this.office = office;
        this.salary = salary;
        this.dateHired = dateHired;
    }
    public String toString(){
        return "Employee: "+name;
    }
}

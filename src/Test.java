import java.time.LocalDate;

public class Test {
    public static void main(String[] args){
        Person p = new Person("Ali", "Tashkent","11222","alimail.com");
        Student s = new Student ("Sara","Samarkand","22333","saramail.com",Student.FRESHMAN);
        Employee e = new Employee("John","London","334444","johnmail","Room12",
              3000, LocalDate.of(2020,5,10)  );
        Faculty f = new Faculty("Dr Smith", "NY", "444555",
                "smith@mail.com", "Room12", 5000,
                LocalDate.of(2018,3,15),
                "10-12", "Professor");

        Staff st = new Staff("Mike", "LA", "555666",
                "mike@mail.com", "Office3", 2500,
                LocalDate.of(2021,7,1),
                "Administrator");
        System.out.println(p);
        System.out.println(s);
        System.out.println(e);
        System.out.println(f);
        System.out.println(st);
    }

}

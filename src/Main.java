
public class Main {
    public static void main(String[] args) {
        EmployeeBook Employee1 = new EmployeeBook();
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович1 ",1,300));
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович2 ",1,400));
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович3 ",2,200));
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович4 ",3,300));
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович5 ",4,100));
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович6 ",5,500));
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович7 ",1,300));
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович8 ",3,200));
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович9 ",4,100));
        Employee1.printIndex4(new Employee("Пупкин Василий Владимирович10 ",5,200));
        System.out.println(Employee1.printIndex4(new Employee("Пупкин Василий Владимирович11 ",2,300)));

        Employee1.printAllEmployees();
        Employee1.calculateAverageSalary();
        Employee1.printTaxes("PROPORTIONAL");
        System.out.println("==============");
        Employee1.printTaxes("PROGRESSIVE");
        System.out.println("==============");
        Employee1.printIndex(3,40);
        System.out.println("==============");
        Employee1.printIndex1(3,180);
        System.out.println("==============");
        Employee1.printIndex2(300,4);
        System.out.println("==============");
        System.out.println(Employee1.printIndex3(new Employee("Пупкин Василий Владимирович9 ",3,150)));
        System.out.println("==============");
        System.out.println(Employee1.printIndex4(new Employee("Пупкин Василий Владимирович9 ",3,150)));
        System.out.println("==============");
        System.out.println(Employee1.printIndex5(4));


    }
}
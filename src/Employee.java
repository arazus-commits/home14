public class Employee {
    private String fullName;
    private int department;
    private int salary;
    private static int counter = 0;
    private int id;


    public Employee(String fullName, int department, int salary) {
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
        counter++;
        this.id = counter;
    }



    public String getFullName() {
        return fullName;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }
    public int getId() {
        return id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return salary == employee.salary;


    }

    @Override
    public String toString() {
        return " ФИО = " +
                this.fullName + " Кабинет = " + this.department + " Зарплата " +
                this.salary + " счетчик = " + this.id;
    }

    public void printShortInfo() {
        System.out.println(" ФИО = " + this.fullName + " Зарплата " + this.salary);
    }
}

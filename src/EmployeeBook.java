public class EmployeeBook {

    private Employee[] employeeMassive;

    public EmployeeBook() {
        this.employeeMassive = new Employee[10];
    }

    public Employee[] getEmployeeMassive() {
        return employeeMassive;
    }

    public void setEmployeeMassive(Employee[] employeeMassive) {
        employeeMassive = employeeMassive;
    }

    public void printAllEmployees() {
        for (Employee element : employeeMassive) {
            if (element != null) {
                System.out.println(element);
            }
        }
    }

    public double calculateAverageSalary() {
        double sum = 0;
        double average = 0;
        int curret = 0;
        for (int i = 0; i < employeeMassive.length; i++) {
            if (employeeMassive[i] == null) {
                break;
            }
            double currentSalary = employeeMassive[i].getSalary();
            sum += currentSalary;
            curret++;
        }
        if (sum != 0) {
            average = sum / curret;
            System.out.println(average);
        }
        return average;

    }

    public void printTaxes(String myParameter) {
        double tax = 0;
        char scheme = ' ';
        if ("PROPORTIONAL".equals(myParameter)) {
            scheme = 'a';
        } else if ("PROGRESSIVE".equals(myParameter)) {
            scheme = 'b';
        }
        for (int i = 0; i < employeeMassive.length; i++) {
            if (employeeMassive[i] != null) {
                tax = employeeMassive[i].getSalary();
                switch (scheme) {
                    case 'a':
                        tax *= 0.13;
                        System.out.println("Значение налога = " + tax);
                        break;
                    case 'b':
                        if (tax < 150) {
                            tax *= 0.13;
                        } else if (tax < 350) {
                            tax *= 0.17;
                        } else if (tax > 350) {
                            tax *= 0.21;
                        }
                        System.out.println("Значение налога = " + tax);
                        break;

                }

            }
        }
    }

    public void printIndex(int department, int percent) {
        int newSalary;
        for (int i = 0; i < employeeMassive.length; i++) {
            if (employeeMassive[i] == null || employeeMassive[i].getDepartment() != department) {
                continue;
            } else {
                newSalary = (employeeMassive[i].getSalary() * percent / 100) + employeeMassive[i].getSalary();
                employeeMassive[i].setSalary(newSalary);
            }
            System.out.println("Новая зарплата сотрудника " + employeeMassive[i]);
        }

    }

    public void printIndex1(int department, int salaryLimit) {

        for (int i = 0; i < employeeMassive.length; i++) {
            if (employeeMassive[i] != null && employeeMassive[i].getSalary() > salaryLimit && employeeMassive[i].getDepartment() == department) {
                employeeMassive[i].printShortInfo();
                System.out.println("Порядковый номер: " + (i + 1));
                break;
            }

        }

    }

    public void printIndex2(double wage, int employeeNumber) {
        int i = 0;
        int cout = 0;
        while (i < employeeMassive.length) {
            if (employeeMassive[i] != null && employeeMassive[i].getSalary() < wage && cout != employeeNumber) {
                employeeMassive[i].printShortInfo();
                cout++;
            }
            if (employeeNumber == cout) {
                break;
            }
            i++;
        }
    }

    public boolean printIndex3(Employee examination) {
        for (int i = 0; i < employeeMassive.length; i++) {
            if (employeeMassive[i] != null && employeeMassive[i].equals(examination)) {
                return true;
            }
        }
        return false;
    }

    public boolean printIndex4(Employee newEmploye) {
        for (int i = 0; i < employeeMassive.length; i++) {
            if (employeeMassive[i] == null) {
                employeeMassive[i] = newEmploye;
                return true;
            }
        }
        return false;
    }
    public Employee printIndex5(int employeId) {
        for (int i = 0; i < employeeMassive.length; i++) {
            if (employeeMassive[i] != null && employeId == employeeMassive[i].getId()) {
                return employeeMassive[i];
            }
        }
        return null;
    }
}






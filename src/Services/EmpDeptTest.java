package Services;

import Model.Department;
import Model.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EmpDeptTest {
//
//    public static void main(String[] args) {
        List<Department> deptlist = Arrays.asList(
                new Department(1, "HR"),
                new Department(2, "IT"),
                new Department(3, "ADMIN"));

        List<Employee> emplist = Arrays.asList(
                new Employee(101, "RAVI", 50000, 1),
                new Employee(102, "SITA", 45000, 1),
                new Employee(103, "KIRAN", 55000, 1),
                new Employee(104, "ANIL", 65000, 1),
                new Employee(105, "PRIYA", 48000, 1),
                new Employee(106, "MANOJ", 100000, 2),
                new Employee(107, "JWALITHA", 75000, 2),
                new Employee(108, "RAKESH", 60000, 2),
                new Employee(109, "SHIVA", 80000, 2),
                new Employee(110, "ABHI", 70000, 2),
                new Employee(111, "NARESH", 60000, 3),
                new Employee(112, "JOHN", 40000, 3));

        public  void printAllEmployee() {
            emplist.forEach(System.out::println);
        }
        public void SalaryGraterThan70000(){
            emplist.stream().filter(emp->emp.getSalary()>70000).forEach(System.out::println);
        }
        public void listEmployeeName(){
            emplist.stream().map(Employee::getName).forEach(System.out::println);
        }
        public void listEmployeeNameINLoweCase() {
//            emplist.stream().map(m->new StringBuilder(m.getName().toLowerCase())).
//                    forEach(System.out::println);
            emplist.stream().map(e -> e.getName().toLowerCase()).forEach(System.out::println);
        }

        public void departmenrt2salrygreatetthen65000() {
            emplist.stream().filter(e -> e.getDeptNumber() == 2)
                    .filter(e -> e.getSalary()>65000)
                    .map(Employee::getName).forEach(System.out::println);
//                    .forEach(System.out::println);

        }
        public void employeeNameStartWIthR(){
            emplist.stream().filter(e->e.getName().startsWith("R")).forEach(System.out::println);
        }

        public void employeeNameIsGreaterThen5(){
            emplist.stream().map(Employee::getName).
                    filter(a->new String(a).length()>5).forEach(System.out::println);


        }
        public void countTheEmployeeInDepartment2(){
            long counts=emplist.stream().filter(e -> e.getDeptNumber() == 2)
                    .count();
        }

        public void getDistinctSalary(){
            emplist.stream().map(Employee::getSalary).distinct().forEach(System.out::println);
        }

        public void giveEveryEmployee100hike(){
            emplist.stream().map(e->e.getSalary()+e.getSalary()).forEach(System.out::println);
        }

        public void sortEmployeeSalaryAscending(){
            emplist.stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);
        }

        public void sortEmployeeSalaryDescending(){
            emplist.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).forEach(System.out::println);
        }

        public void sortEmployeByNameAlbhateically(){
            emplist.stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
        }

        public void sortByDeptidAscendingthenSalarydescneding(){
            emplist.stream().sorted(Comparator.comparing(Employee::getDeptNumber)
                    .thenComparing(Employee::getSalary).reversed()).forEach(System.out::println);
        }
        public void top3HighestPaidEmployee(){
            emplist.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
                    .distinct()
                    .limit(3).forEachOrdered(a->System.out.println(a.getName()));
        }

        public void lowestPaidEmployee(){
            emplist.stream().sorted(Comparator.comparing(Employee::getSalary))
                    .distinct()
                    .limit(3).forEachOrdered(a->System.out.println(a.getName()));
        }
        public void secondHighestSalary(){
            emplist.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
                    .distinct()
                    .skip(1)
                    .forEachOrdered(a->System.out.println(a.getSalary()));
        }

        public void highestPaidEmployee(){
//            emplist.stream().max(Comparator.comparing(Employee::getSalary))
//                    .ge
//                    .ifPresent(System.out::println);
            emplist.stream().max(Comparator.comparing(Employee::getSalary)).ifPresent(System.out::println);
        }

        public void lowestPaidEmployee2(){
            emplist.stream().min(Comparator.comparing(Employee::getSalary)).ifPresent(System.out::println);
        }
        public void findFirstEmployeeWhoseNameStartWithA(){
            emplist.stream().filter(e -> e.getName().startsWith("A"))
                    .findFirst().ifPresent(System.out::println);
        }




//    }

}


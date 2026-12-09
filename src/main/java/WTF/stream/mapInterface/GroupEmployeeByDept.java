package WTF.stream.mapInterface;
import java.util.*;
import java.util.stream.Collectors;

public class GroupEmployeeByDept {
    public static void main(String[] args){
        List<Employee> employees = List.of(new Employee("John", "IT"),
                new Employee("Tom","HR"),
                new Employee("Sam", "IT"),
                new Employee("David", "HR")
                );

        // use collectors.groupingBy

        Map<String, List<String>> result= employees.stream().collect(Collectors.groupingBy(Employee::dept,Collectors.mapping(Employee::name, Collectors.toList())));
        System.out.println(result);

    }
}

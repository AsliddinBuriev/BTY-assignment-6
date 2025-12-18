package adapter;

import java.util.ArrayList;
import java.util.List;

public class EmployeeAdapter implements ITarget {
    private final BillingSystem thirdPartyBillingSystem = new BillingSystem();

    @Override
    public void processCompanySalary(String[][] employeesArray) {
        List<Employee> employeeList = new ArrayList<>();

        for (int i = 0; i < employeesArray.length; i++) {
            int id = Integer.parseInt(employeesArray[i][0]);
            String name = employeesArray[i][1];
            String designation = employeesArray[i][2];
            double salary = Double.parseDouble(employeesArray[i][3]);

            employeeList.add(new Employee(id, name, designation, salary));
        }

        thirdPartyBillingSystem.processSalary(employeeList);
    }
}

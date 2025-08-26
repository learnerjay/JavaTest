import java.util.*;
import java.time.LocalDate;

// Interface for common operations
interface Operations {
    double calculateTotal();
    void displayInfo();
}

// Abstract base class
abstract class Person implements Operations {
    protected String name;
    protected int id;
    protected LocalDate joinDate;
    
    public Person(String name, int id, LocalDate joinDate) {
        this.name = name;
        this.id = id;
        this.joinDate = joinDate;
    }
    
    public abstract String getRole();
    
    // Common method implementation
    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Join Date: " + joinDate);
    }
}

// Employee class extending Person
class Employee extends Person {
    private double salary;
    private String department;
    private List<String> skills;
    
    public Employee(String name, int id, LocalDate joinDate, double salary, String department) {
        super(name, id, joinDate);
        this.salary = salary;
        this.department = department;
        this.skills = new ArrayList<>();
    }
    
    public void addSkill(String skill) {
        skills.add(skill);
    }
    
    public List<String> getSkills() {
        return new ArrayList<>(skills);
    }
    
    @Override
    public String getRole() {
        return "Employee";
    }
    
    @Override
    public double calculateTotal() {
        return salary * 12; // Annual salary
    }
    
    public void applyRaise(double percentage) {
        salary += salary * (percentage / 100);
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Role: " + getRole() + ", Department: " + department + 
                          ", Salary: $" + salary + ", Skills: " + skills);
    }
}

// Manager class extending Employee
class Manager extends Employee {
    private int teamSize;
    private double bonus;
    
    public Manager(String name, int id, LocalDate joinDate, double salary, 
                  String department, int teamSize, double bonus) {
        super(name, id, joinDate, salary, department);
        this.teamSize = teamSize;
        this.bonus = bonus;
    }
    
    @Override
    public String getRole() {
        return "Manager";
    }
    
    @Override
    public double calculateTotal() {
        return super.calculateTotal() + bonus;
    }
    
    public void conductMeeting() {
        System.out.println(name + " is conducting a meeting with " + teamSize + " team members.");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Team Size: " + teamSize + ", Bonus: $" + bonus);
    }
}

// Project class
class Project {
    private String projectName;
    private String client;
    private double budget;
    private LocalDate deadline;
    private boolean completed;
    
    public Project(String projectName, String client, double budget, LocalDate deadline) {
        this.projectName = projectName;
        this.client = client;
        this.budget = budget;
        this.deadline = deadline;
        this.completed = false;
    }
    
    public void markCompleted() {
        this.completed = true;
    }
    
    public boolean isOverdue() {
        return LocalDate.now().isAfter(deadline) && !completed;
    }
    
    public double calculateRemainingBudget(double spent) {
        return budget - spent;
    }
    
    public void displayProjectInfo() {
        System.out.println("Project: " + projectName + ", Client: " + client + 
                          ", Budget: $" + budget + ", Deadline: " + deadline +
                          ", Completed: " + completed);
    }
}

// Department class with composition
class Department {
    private String name;
    private List<Employee> employees;
    private double budget;
    
    public Department(String name, double budget) {
        this.name = name;
        this.budget = budget;
        this.employees = new ArrayList<>();
    }
    
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    
    public double calculateTotalSalaries() {
        return employees.stream()
                       .mapToDouble(Employee::calculateTotal)
                       .sum();
    }
    
    public double getRemainingBudget() {
        return budget - calculateTotalSalaries();
    }
    
    public List<Employee> getEmployeesBySkill(String skill) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getSkills().contains(skill)) {
                result.add(emp);
            }
        }
        return result;
    }
    
    public void displayDepartmentInfo() {
        System.out.println("Department: " + name + ", Budget: $" + budget +
                          ", Employees: " + employees.size());
        System.out.println("Total Salaries: $" + calculateTotalSalaries() +
                          ", Remaining Budget: $" + getRemainingBudget());
    }
}

// Utility class with static methods
class CompanyUtils {
    public static double calculateAverageSalary(List<Employee> employees) {
        if (employees.isEmpty()) return 0;
        return employees.stream()
                       .mapToDouble(emp -> emp.calculateTotal() / 12)
                       .average()
                       .orElse(0);
    }
    
    public static List<Employee> filterEmployeesByDepartment(List<Employee> employees, String department) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            // This would need department field access - simplified for example
            result.add(emp);
        }
        return result;
    }
    
    public static void sortEmployeesByName(List<Employee> employees) {
        employees.sort(Comparator.comparing(emp -> emp.name));
    }
}

// Main application class
public class CompanyManagementSystem {
    private List<Employee> employees;
    private List<Department> departments;
    private List<Project> projects;
    
    public CompanyManagementSystem() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
        this.projects = new ArrayList<>();
    }
    
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    
    public void addDepartment(Department department) {
        departments.add(department);
    }
    
    public void addProject(Project project) {
        projects.add(project);
    }
    
    public Employee findEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp.id == id) {
                return emp;
            }
        }
        return null;
    }
    
    public void processSalaryIncreases(double percentage) {
        for (Employee emp : employees) {
            emp.applyRaise(percentage);
        }
    }
    
    public void displayAllEmployees() {
        System.out.println("\n=== ALL EMPLOYEES ===");
        for (Employee emp : employees) {
            emp.displayInfo();
            System.out.println("-----------");
        }
    }
    
    public void displayCompanySummary() {
        System.out.println("\n=== COMPANY SUMMARY ===");
        System.out.println("Total Employees: " + employees.size());
        System.out.println("Total Departments: " + departments.size());
        System.out.println("Total Projects: " + projects.size());
        
        double totalSalaries = employees.stream()
                                      .mapToDouble(Employee::calculateTotal)
                                      .sum();
        System.out.println("Total Annual Salaries: $" + totalSalaries);
    }
    
    // Method demonstrating various operations
    public void demonstrateFeatures() {
        // Create some employees
        Employee emp1 = new Employee("John Doe", 1, LocalDate.of(2020, 1, 15), 50000, "Engineering");
        emp1.addSkill("Java");
        emp1.addSkill("Spring");
        
        Manager mgr1 = new Manager("Jane Smith", 2, LocalDate.of(2018, 3, 10), 80000, 
                                  "Engineering", 5, 10000);
        mgr1.addSkill("Leadership");
        mgr1.addSkill("Project Management");
        
        // Create department
        Department engineering = new Department("Engineering", 1000000);
        engineering.addEmployee(emp1);
        engineering.addEmployee(mgr1);
        
        // Create project
        Project project1 = new Project("Website Redesign", "ABC Corp", 50000, 
                                     LocalDate.of(2024, 12, 31));
        
        // Add to system
        addEmployee(emp1);
        addEmployee(mgr1);
        addDepartment(engineering);
        addProject(project1);
        
        // Demonstrate various operations
        displayAllEmployees();
        displayCompanySummary();
        
        // Demonstrate method calls
        mgr1.conductMeeting();
        emp1.applyRaise(10);
        
        System.out.println("\nAfter 10% raise:");
        emp1.displayInfo();
        
        // Demonstrate interface method
        System.out.println("\nAnnual total for manager: $" + mgr1.calculateTotal());
        
        // Demonstrate utility methods
        double avgSalary = CompanyUtils.calculateAverageSalary(employees);
        System.out.println("Average monthly salary: $" + avgSalary);
    }
    
    public static void main(String[] args) {
        CompanyManagementSystem system = new CompanyManagementSystem();
        system.demonstrateFeatures();
        
        // Additional demonstration
        System.out.println("\n=== ADDITIONAL DEMONSTRATION ===");
        
        // Create more employees
        Employee emp2 = new Employee("Bob Johnson", 3, LocalDate.of(2021, 6, 1), 45000, "Marketing");
        Employee emp3 = new Employee("Alice Brown", 4, LocalDate.of(2019, 8, 20), 55000, "Sales");
        
        system.addEmployee(emp2);
        system.addEmployee(emp3);
        
        // Process company-wide raise
        system.processSalaryIncreases(5);
        
        system.displayAllEmployees();
        system.displayCompanySummary();
        
        // Find employee by ID
        Employee found = system.findEmployeeById(3);
        if (found != null) {
            System.out.println("\nFound employee: " + found.name);
        }
    }
}

/*
Employee Weekly Scheduling Application
Language: Java
*/

import java.util.*;

public class ScheduleJava {

    static final String[] DAYS = {"Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"};

    static final String[] SHIFTS = {"Morning", "Afternoon", "Evening"};

    static final int MAX_DAYS_PER_EMPLOYEE = 5;
    static final int MIN_EMPLOYEES_PER_SHIFT = 2;

    static class Employee {
        String name;
        Map<String, String> preferences;
        int assignedDays;

        Employee(String name) {
            this.name = name;
            this.preferences = new HashMap<>();
            this.assignedDays = 0;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int count = scanner.nextInt();
        scanner.nextLine();

        List<Employee> employees = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            System.out.print("\nEmployee name: ");
            String name = scanner.nextLine();
            Employee emp = new Employee(name);

            for (String day : DAYS) {
                System.out.print(name + "'s preferred shift for " + day + ": ");
                String preference = scanner.nextLine();
                emp.preferences.put(day, preference);
            }

            employees.add(emp);
        }

        Map<String, Map<String, List<String>>> schedule = initializeSchedule();
        assignShifts(employees, schedule);
        printSchedule(schedule);
    }

    static Map<String, Map<String, List<String>>> initializeSchedule() {
        Map<String, Map<String, List<String>>> schedule = new HashMap<>();

        for (String day : DAYS) {
            schedule.put(day, new HashMap<>());
            for (String shift : SHIFTS) {
                schedule.get(day).put(shift, new ArrayList<>());
            }
        }

        return schedule;
    }

    static void assignShifts(List<Employee> employees,
                             Map<String, Map<String, List<String>>> schedule) {

        Random random = new Random();

        for (String day : DAYS) {
            for (Employee emp : employees) {

                if (emp.assignedDays >= MAX_DAYS_PER_EMPLOYEE)
                    continue;

                String preferred = emp.preferences.get(day);

                if (schedule.get(day).get(preferred).size() < MIN_EMPLOYEES_PER_SHIFT) {
                    schedule.get(day).get(preferred).add(emp.name);
                    emp.assignedDays++;
                } else {
                    for (String shift : SHIFTS) {
                        if (schedule.get(day).get(shift).size() < MIN_EMPLOYEES_PER_SHIFT) {
                            schedule.get(day).get(shift).add(emp.name);
                            emp.assignedDays++;
                            break;
                        }
                    }
                }
            }
        }

        for (String day : DAYS) {
            for (String shift : SHIFTS) {

                while (schedule.get(day).get(shift).size() < MIN_EMPLOYEES_PER_SHIFT) {

                    List<Employee> eligible = new ArrayList<>();

                    for (Employee emp : employees) {
                        if (emp.assignedDays < MAX_DAYS_PER_EMPLOYEE &&
                                !schedule.get(day).get(shift).contains(emp.name)) {
                            eligible.add(emp);
                        }
                    }

                    if (eligible.isEmpty())
                        break;

                    Employee chosen = eligible.get(random.nextInt(eligible.size()));
                    schedule.get(day).get(shift).add(chosen.name);
                    chosen.assignedDays++;
                }
            }
        }
    }

    static void printSchedule(Map<String, Map<String, List<String>>> schedule) {

        System.out.println("\n========== FINAL WEEKLY SCHEDULE ==========\n");

        for (String day : DAYS) {
            System.out.println("--- " + day + " ---");
            for (String shift : SHIFTS) {
                System.out.println(shift + ": " + schedule.get(day).get(shift));
            }
            System.out.println();
        }
    }
}

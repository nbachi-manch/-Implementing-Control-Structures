// EmployeeSchedule.java

import java.util.*;

public class EmployeeSchedule {

    static String[] days = {
            "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"
    };

    static String[] shifts = {
            "Morning", "Afternoon", "Evening"
    };

    public static void main(String[] args) {

        Map<String, Map<String, String>> preferences = new HashMap<>();

        addEmployee(preferences, "Alice",
                new String[]{"Morning", "Morning", "Afternoon", "Evening", "Morning", "Afternoon", "Evening"});

        addEmployee(preferences, "Bob",
                new String[]{"Afternoon", "Evening", "Morning", "Morning", "Afternoon", "Evening", "Morning"});

        addEmployee(preferences, "Charlie",
                new String[]{"Evening", "Morning", "Evening", "Afternoon", "Morning", "Morning", "Afternoon"});

        addEmployee(preferences, "David",
                new String[]{"Morning", "Afternoon", "Morning", "Evening", "Evening", "Morning", "Morning"});

        addEmployee(preferences, "Emma",
                new String[]{"Afternoon", "Morning", "Afternoon", "Morning", "Evening", "Afternoon", "Evening"});

        addEmployee(preferences, "Frank",
                new String[]{"Evening", "Evening", "Morning", "Morning", "Afternoon", "Evening", "Morning"});

        // Schedule structure
        Map<String, Map<String, List<String>>> schedule = new HashMap<>();

        for (String day : days) {
            schedule.put(day, new HashMap<>());

            for (String shift : shifts) {
                schedule.get(day).put(shift, new ArrayList<>());
            }
        }

        // Days worked count
        Map<String, Integer> daysWorked = new HashMap<>();

        for (String employee : preferences.keySet()) {
            daysWorked.put(employee, 0);
        }

        // Assign preferred shifts
        for (String employee : preferences.keySet()) {

            Map<String, String> employeePrefs = preferences.get(employee);

            for (String day : days) {

                String preferredShift = employeePrefs.get(day);

                boolean alreadyWorking = false;

                for (String shift : shifts) {
                    if (schedule.get(day).get(shift).contains(employee)) {
                        alreadyWorking = true;
                    }
                }

                if (!alreadyWorking && daysWorked.get(employee) < 5) {

                    if (schedule.get(day).get(preferredShift).size() < 2) {

                        schedule.get(day).get(preferredShift).add(employee);

                        daysWorked.put(employee,
                                daysWorked.get(employee) + 1);

                    } else {

                        boolean assigned = false;

                        // Try another shift same day
                        for (String otherShift : shifts) {

                            if (!otherShift.equals(preferredShift)) {

                                if (schedule.get(day).get(otherShift).size() < 2) {

                                    schedule.get(day).get(otherShift).add(employee);

                                    daysWorked.put(employee,
                                            daysWorked.get(employee) + 1);

                                    assigned = true;
                                    break;
                                }
                            }
                        }

                        // Try next day
                        if (!assigned) {

                            int nextDayIndex =
                                    (Arrays.asList(days).indexOf(day) + 1) % 7;

                            String nextDay = days[nextDayIndex];

                            for (String otherShift : shifts) {

                                if (schedule.get(nextDay).get(otherShift).size() < 2) {

                                    schedule.get(nextDay).get(otherShift).add(employee);

                                    daysWorked.put(employee,
                                            daysWorked.get(employee) + 1);

                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }

        // Ensure minimum 2 employees per shift
        Random random = new Random();

        List<String> employees =
                new ArrayList<>(preferences.keySet());

        for (String day : days) {

            for (String shift : shifts) {

                while (schedule.get(day).get(shift).size() < 2) {

                    List<String> availableEmployees =
                            new ArrayList<>();

                    for (String employee : employees) {

                        boolean worksToday = false;

                        for (String s : shifts) {

                            if (schedule.get(day).get(s)
                                    .contains(employee)) {

                                worksToday = true;
                            }
                        }

                        if (!worksToday &&
                                daysWorked.get(employee) < 5) {

                            availableEmployees.add(employee);
                        }
                    }

                    if (!availableEmployees.isEmpty()) {

                        String chosen =
                                availableEmployees.get(
                                        random.nextInt(
                                                availableEmployees.size()));

                        schedule.get(day).get(shift).add(chosen);

                        daysWorked.put(chosen,
                                daysWorked.get(chosen) + 1);

                    } else {
                        break;
                    }
                }
            }
        }

        // Print final schedule
        System.out.println("\nFINAL EMPLOYEE SCHEDULE\n");

        for (String day : days) {

            System.out.println("===== " + day + " =====");

            for (String shift : shifts) {

                System.out.println(
                        shift + ": " +
                                String.join(", ",
                                        schedule.get(day).get(shift))
                );
            }

            System.out.println();
        }
    }

    // Helper method
    static void addEmployee(
            Map<String, Map<String, String>> preferences,
            String employee,
            String[] shiftPrefs) {

        Map<String, String> prefs = new HashMap<>();

        for (int i = 0; i < days.length; i++) {
            prefs.put(days[i], shiftPrefs[i]);
        }

        preferences.put(employee, prefs);
    }
}
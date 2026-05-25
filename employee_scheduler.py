# employee_schedule.py
import random

# Days and shifts
days = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"]
shifts = ["Morning", "Afternoon", "Evening"]

# Employee preferences
employee_preferences = {
    "Alice": {
        "Monday": "Morning",
        "Tuesday": "Morning",
        "Wednesday": "Afternoon",
        "Thursday": "Evening",
        "Friday": "Morning",
        "Saturday": "Afternoon",
        "Sunday": "Evening"
    },
    "Bob": {
        "Monday": "Afternoon",
        "Tuesday": "Evening",
        "Wednesday": "Morning",
        "Thursday": "Morning",
        "Friday": "Afternoon",
        "Saturday": "Evening",
        "Sunday": "Morning"
    },
    "Charlie": {
        "Monday": "Evening",
        "Tuesday": "Morning",
        "Wednesday": "Evening",
        "Thursday": "Afternoon",
        "Friday": "Morning",
        "Saturday": "Morning",
        "Sunday": "Afternoon"
    },
    "David": {
        "Monday": "Morning",
        "Tuesday": "Afternoon",
        "Wednesday": "Morning",
        "Thursday": "Evening",
        "Friday": "Evening",
        "Saturday": "Morning",
        "Sunday": "Morning"
    },
    "Emma": {
        "Monday": "Afternoon",
        "Tuesday": "Morning",
        "Wednesday": "Afternoon",
        "Thursday": "Morning",
        "Friday": "Evening",
        "Saturday": "Afternoon",
        "Sunday": "Evening"
    },
    "Frank": {
        "Monday": "Evening",
        "Tuesday": "Evening",
        "Wednesday": "Morning",
        "Thursday": "Morning",
        "Friday": "Afternoon",
        "Saturday": "Evening",
        "Sunday": "Morning"
    }
}

# Schedule structure
schedule = {}
employee_days_worked = {}

# Initialize counters
for employee in employee_preferences:
    employee_days_worked[employee] = 0

# Initialize schedule
for day in days:
    schedule[day] = {}
    for shift in shifts:
        schedule[day][shift] = []

# Step 1: Assign preferred shifts
for employee, preferences in employee_preferences.items():

    for day in days:

        preferred_shift = preferences[day]

        # Check constraints
        already_working = False

        for shift in shifts:
            if employee in schedule[day][shift]:
                already_working = True

        if not already_working and employee_days_worked[employee] < 5:

            # Limit 2 employees per shift initially
            if len(schedule[day][preferred_shift]) < 2:
                schedule[day][preferred_shift].append(employee)
                employee_days_worked[employee] += 1

            else:
                # Conflict resolution
                assigned = False

                # Try another shift same day
                for other_shift in shifts:
                    if other_shift != preferred_shift:
                        if len(schedule[day][other_shift]) < 2:
                            schedule[day][other_shift].append(employee)
                            employee_days_worked[employee] += 1
                            assigned = True
                            break

                # Try next day
                if not assigned:
                    next_day_index = (days.index(day) + 1) % 7
                    next_day = days[next_day_index]

                    for other_shift in shifts:
                        if len(schedule[next_day][other_shift]) < 2:
                            schedule[next_day][other_shift].append(employee)
                            employee_days_worked[employee] += 1
                            assigned = True
                            break

# Step 2: Ensure minimum staffing (2 employees per shift)
employees = list(employee_preferences.keys())

for day in days:
    for shift in shifts:

        while len(schedule[day][shift]) < 2:

            available_employees = []

            for employee in employees:

                # Employee not already working that day
                works_today = False

                for s in shifts:
                    if employee in schedule[day][s]:
                        works_today = True

                if not works_today and employee_days_worked[employee] < 5:
                    available_employees.append(employee)

            if available_employees:
                chosen_employee = random.choice(available_employees)
                schedule[day][shift].append(chosen_employee)
                employee_days_worked[chosen_employee] += 1
            else:
                break

# Output final schedule
print("\nFINAL EMPLOYEE SCHEDULE\n")

for day in days:
    print(f"===== {day} =====")

    for shift in shifts:
        print(f"{shift}: {', '.join(schedule[day][shift])}")

    print()
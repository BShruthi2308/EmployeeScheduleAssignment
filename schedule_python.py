"""
Employee Weekly Scheduling Application
Language: Python
"""

import random

DAYS = ["Monday", "Tuesday", "Wednesday", "Thursday",
        "Friday", "Saturday", "Sunday"]

SHIFTS = ["Morning", "Afternoon", "Evening"]

MAX_DAYS_PER_EMPLOYEE = 5
MIN_EMPLOYEES_PER_SHIFT = 2


def collect_employee_data():
    employees = {}
    total = int(input("Enter number of employees: "))

    for _ in range(total):
        name = input("\nEmployee name: ").strip()
        employees[name] = {
            "preferences": {},
            "assigned_days": 0
        }

        for day in DAYS:
            pref = input(f"{name}'s preferred shift for {day} "
                         f"(Morning/Afternoon/Evening): ").strip()
            employees[name]["preferences"][day] = pref

    return employees


def initialize_schedule():
    return {day: {shift: [] for shift in SHIFTS} for day in DAYS}


def assign_shifts(employees):
    schedule = initialize_schedule()

    for day in DAYS:
        for name, data in employees.items():

            if data["assigned_days"] >= MAX_DAYS_PER_EMPLOYEE:
                continue

            preferred_shift = data["preferences"][day]

            if len(schedule[day][preferred_shift]) < MIN_EMPLOYEES_PER_SHIFT:
                schedule[day][preferred_shift].append(name)
                data["assigned_days"] += 1
            else:
                for shift in SHIFTS:
                    if len(schedule[day][shift]) < MIN_EMPLOYEES_PER_SHIFT:
                        schedule[day][shift].append(name)
                        data["assigned_days"] += 1
                        break

    for day in DAYS:
        for shift in SHIFTS:

            while len(schedule[day][shift]) < MIN_EMPLOYEES_PER_SHIFT:

                eligible = [
                    name for name, data in employees.items()
                    if data["assigned_days"] < MAX_DAYS_PER_EMPLOYEE
                    and name not in schedule[day][shift]
                ]

                if not eligible:
                    break

                selected = random.choice(eligible)
                schedule[day][shift].append(selected)
                employees[selected]["assigned_days"] += 1

    return schedule


def display_schedule(schedule):
    print("\n========== FINAL WEEKLY SCHEDULE ==========\n")

    for day in DAYS:
        print(f"--- {day} ---")
        for shift in SHIFTS:
            employees = ", ".join(schedule[day][shift])
            print(f"{shift}: {employees}")
        print()


def main():
    employees = collect_employee_data()
    schedule = assign_shifts(employees)
    display_schedule(schedule)


if __name__ == "__main__":
    main()

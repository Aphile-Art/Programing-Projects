expenses = []


def add_expense():
    name = input("Enter expense name: ")
    category = input("Enter category: ")
    amount = float(input("Enter amount: R"))

    if amount <= 0:
        print("Expense must be greater than R0.")
        return

    expense = {
        "name": name,
        "category": category,
        "amount": amount
    }

    expenses.append(expense)

    print(f"R{amount:.2f} added successfully.")


def show_expenses():
    if len(expenses) == 0:
        print("\nNo expenses recorded.")
        return

    print("\n===== ALL EXPENSES =====")

    for i in range(len(expenses)):
        print(
            f"{i + 1}. "
            f"{expenses[i]['name']} | "
            f"{expenses[i]['category']} | "
            f"R{expenses[i]['amount']:.2f}"
        )


def total_expenses():
    total = 0

    for expense in expenses:
        total += expense["amount"]

    return total


def calculate_average():
    if len(expenses) == 0:
        return 0

    return total_expenses() / len(expenses)


def biggest_expense():
    if len(expenses) == 0:
        return None

    biggest = expenses[0]

    for expense in expenses:
        if expense["amount"] > biggest["amount"]:
            biggest = expense

    return biggest


def smallest_expense():
    if len(expenses) == 0:
        return None

    smallest = expenses[0]

    for expense in expenses:
        if expense["amount"] < smallest["amount"]:
            smallest = expense

    return smallest


def category_total():
    category = input("Enter category: ")

    total = 0

    for expense in expenses:
        if expense["category"].lower() == category.lower():
            total += expense["amount"]

    print(f"Total spent on {category}: R{total:.2f}")


def show_summary(income):
    if len(expenses) == 0:
        print("\nNo expenses recorded.")
        return

    total = total_expenses()
    average = calculate_average()
    biggest = biggest_expense()
    smallest = smallest_expense()

    remaining = income - total

    percentage = (total / income) * 100

    print("\n========== EXPENSE SUMMARY ==========")

    print(f"Monthly income:       R{income:.2f}")
    print(f"Total expenses:       R{total:.2f}")
    print(f"Money remaining:      R{remaining:.2f}")
    print(f"Average expense:      R{average:.2f}")
    print(f"Percentage spent:     {percentage:.2f}%")

    print("\nBiggest expense:")
    print(f"{biggest['name']} - R{biggest['amount']:.2f}")

    print("\nSmallest expense:")
    print(f"{smallest['name']} - R{smallest['amount']:.2f}")


def expense_tracker():

    print("===================================")
    print("        EXPENSE TRACKER")
    print("===================================")

    income = float(input("Enter your monthly income: R"))

    while True:

        print("\n========== MENU ==========")
        print("1. Add expense")
        print("2. View expenses")
        print("3. Total expenses")
        print("4. Average expense")
        print("5. Biggest expense")
        print("6. Smallest expense")
        print("7. Category total")
        print("8. Full summary")
        print("9. Exit")

        choice = input("Choose an option: ")

        if choice == "1":
            add_expense()

        elif choice == "2":
            show_expenses()

        elif choice == "3":
            total = total_expenses()
            print(f"\nTotal expenses: R{total:.2f}")

        elif choice == "4":
            average = calculate_average()
            print(f"\nAverage expense: R{average:.2f}")

        elif choice == "5":
            biggest = biggest_expense()

            if biggest is None:
                print("\nNo expenses recorded.")
            else:
                print(
                    f"\nBiggest expense: "
                    f"{biggest['name']} - R{biggest['amount']:.2f}"
                )

        elif choice == "6":
            smallest = smallest_expense()

            if smallest is None:
                print("\nNo expenses recorded.")
            else:
                print(
                    f"\nSmallest expense: "
                    f"{smallest['name']} - R{smallest['amount']:.2f}"
                )

        elif choice == "7":
            category_total()

        elif choice == "8":
            show_summary(income)

        elif choice == "9":
            print("\nThank you for using the Expense Tracker!")
            break

        else:
            print("\nInvalid option. Please try again.")


expense_tracker()

    

    
    
    
    
    


    
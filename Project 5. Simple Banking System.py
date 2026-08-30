
balance = 1000.00
transactions = []


def show_balance():
    print(f"\nYour balance is: R{balance:.2f}")


def deposit():
    global balance

    amount = float(input("Enter amount to deposit: R"))

    if amount > 0:
        balance += amount
        transactions.append(f"Deposited R{amount:.2f}")
        print(f"R{amount:.2f} deposited successfully.")
    else:
        print("Amount must be greater than 0.")


def withdraw():
    global balance

    amount = float(input("Enter amount to withdraw: R"))

    if amount <= 0:
        print("Amount must be greater than 0.")
    elif amount > balance:
        print("Insufficient funds.")
    else:
        balance -= amount
        transactions.append(f"Withdrew R{amount:.2f}")
        print(f"R{amount:.2f} withdrawn successfully.")


def view_transactions():
    print("\n--- Transaction History ---")

    if len(transactions) == 0:
        print("No transactions yet.")
    else:
        for transaction in transactions:
            print(transaction)


def banking_system():
    while True:
        print("\n===== BANKING SYSTEM =====")
        print("1. Check Balance")
        print("2. Deposit")
        print("3. Withdraw")
        print("4. Transaction History")
        print("5. Exit")

        choice = input("Choose an option: ")

        if choice == "1":
            show_balance()

        elif choice == "2":
            deposit()

        elif choice == "3":
            withdraw()

        elif choice == "4":
            view_transactions()

        elif choice == "5":
            print("Thank you for using the banking system.")
            break

        else:
            print("Invalid option. Please try again.")


banking_system()





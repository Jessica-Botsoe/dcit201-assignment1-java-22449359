Name: Botsoe Jessica Makafui
Student ID:22449359

(setBalance(), getPin(), and public balance)
Why there is no setBalance(): Allowing arbitrary balance overwrites bypasses business rules like non-negative deposits, PIN checks, overdraft protection, and transaction/daily-limit accounting.
Why there is no getPin(): Exposing the PIN through a getter leaks credentials in memory/logs and defeats encapsulation; authentication should happen inside methods like withdraw() and changePin().
What could go wrong if balance were public:
External code could set balance to negative numbers or arbitrarily inflate it (fraud/corruption).
Direct mutations would skip transactionCount and withdrawnToday updates, breaking auditability and the daily limit.
Concurrent or careless edits could make transfer() non-atomic, risking lost or duplicated funds.
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
Compile-Time Polymorphism (Static Binding / Overloading)
Payroll.calculateBonus(Employee e) vs. Payroll.calculateBonus(Employee e, double percent): The compiler picks which overload to call at compile time based on the number and types of arguments passed.
System.out.println(...) / String.format(...): Resolving which overloaded formatting/printing signature matches the argument types also happens before execution.
Run-Time Polymorphism (Dynamic Dispatch / Overriding)
e.calculatePay() and e.getRole() inside Payroll.totalPayroll() and Employee.toString(): The actual method implementation runs based on the object's real runtime class (Employee, HourlyEmployee, CommissionEmployee, or Intern).
System.out.println(e): Invokes Employee.toString(), which in turn calls getRole() and calculatePay() dynamically on the concrete instance.
**GitHub Repository:**  
https://github.com/Jessica-Botsoe/dcit201-assignment1-java-22449359
## How to Run the Programs

Each question is stored in its own folder.

1. Open the project folder in VS Code.
2. Open the terminal.
3. Navigate into the folder for the question you want to run.
4. Compile the Java files using:

   `javac *.java`

5. Run the test class using the appropriate command:

   - Question 1: `java WalletTest`
   - Question 2: `java VehicleTest`
   - Question 3: `java PayrollTest`
   - Question 4: `java NotificationTest`

Note: Run each command from inside its corresponding question folder. The test class names must match the actual filenames in your repository.

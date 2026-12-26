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

# *PERSONAL FINANCE TRACKER*



Phase 1- 
Add - Deposit Transaction
Remove - Withdrawal Transaction
List - List of transaction All the category of (add/remove) "Deposit/Withdrawl" made
View - View the amount money in my account


# Financial Tracker Application
A very basic personal finance management capability may help navigate obtainable funds.
This little java desktop application is develop to facilitate users so that they can carry out the daily financial activities in an efficient and swift manner. It is set for the purpose of resolving fundamental problems regarding the track for the personal finances with aid of the user-friendly interface for the recording of the transactions, visualization of the expenses and analysis of the spending habits throughout the given period of time.

My application will help people feel that they have a channel to share their experiences and connect with others who are going through similar challenges.
The Financial Tracker will allow users to:The Financial Tracker will allow users to:

## Record transactions: Such things as of income or expenses of many types.
View financial summaries: Let show them weekly, monthly, and yearly balances and spending reports.
Budget management: Make and manage personal budgets by ledgering each category of spending.
Save and restore state: A user will be able to save his financial data and can resume the activity of transaction from where it has been left over at any time.
Who will use it?
It is a tool for all those individuals who plan to meet their financial objectives without a hassle, whether it is a student tracking his or her monthly allowance, or an expert, earning and spending at the same time.

What is the main value of the project for you?
One the one hand I think that budgeting and financial planning are key for the personal and financial wellbeing, on the other I am sure that this tool can not only simplify them but also serve as a good basis for the beginner investor's healthier financial habits. So this efforts will gear intensive studying into Java's functionalities for decent and flexible desktop apps ensuing.

## Key Features:

Additionally to more mental health features for the app, robustness tools would have the highest priority.
/Bold typeface to demonstrate fun and interactive details.
List of Initial Features:

V1:-
#### Add - Deposit Transaction
#### Remove - Withdrawal Transaction
#### List - List of transaction All the category of (add/remove) "Deposit/Withdrawl" made
#### View - View the amount money in my account

V2- 
#### 2 New things that can be done:
#### Be able to save Data while Quiting
#### Load the previous entered data after reentering the application
#### If Quit without saving data will be lost



Phase 3-


Instructions for Grader


1. Prerequisites:

JDK has been installed and now configured.

2. Running the Application:

Execute: Run LogoSplashScreen.java that is under main class. 
Which will run the logo for a few seconds after loading the splash screen. 

Automatic Launch:
Financial tracker GUI (FinanceTrackerGUI) that launches after that splash screen finishes its task
will also be a part of the program.



3. Let us go ahead and try this too!

Adding a Transaction:

If it is a deposit, select "Deposit" from the dropdown menu;
if it is a withdrawal, select "Withdrawal" from the dropdown menu.
In the text box 'Amount' type in the mission of the donation.
Do the whole text about the transaction in the "Description" box. On the page, "Add Transaction" button is clicked.



4. Visual Component-

When App turn to the screen, the application logo will shown as a splash screen.



5. 
Saving: Click the "Save" button in order to save the current transactions into a file named financesTracker.json located in the project's data directory.
Loading: By clicking on the "LOAD" button, you will load the finance tracker from the financeTracking.json file.




Phase 4 Task 3-

1)I would Introduce an EventLogger interface to decrease coupling between Account and EventLog,
adhering to the Dependency Inversion Principle.

2)I would also create Transactable interface for the Transaction class to separate transaction operations from JSON persistence,
in line with the Single Responsibility Principle.

This refactoring would improve maintainability, flexibility for future changes, and system scalability.
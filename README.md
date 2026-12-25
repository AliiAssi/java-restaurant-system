# Java restaurant system

A desktop app for running a restaurant, built with Java Swing and MySQL. I built it with Ali Diab to practice object-oriented design patterns.

## What it does

- **Admins** manage admins, chefs and products, and see salaries.
- **Chefs** see their salary and bonus, and update or cancel orders.

There is no customer side. The orders come from the sample data.

## Design patterns

| Pattern | Used for | Folder in `src/Model` |
|---|---|---|
| Strategy | Salary rules for admins and chefs | `Strategy_Pattern_forSalaryCalculation` |
| Command | Updating and canceling orders | `CommandDesignPatternForOrderActions` |
| Decorator | Turning a product into a combo | `ProductPackage` |
| Adapter | Converting salaries to another unit | `adapterDesignPattern` |
| Singleton | One shared database connection | `DataBaseConnection.java` |

## Run it

You need Java, MySQL (XAMPP works) and an IDE such as IntelliJ IDEA.

1. Create a database named `restaurant management system`, with the spaces.
2. Import `DataBase/restaurant_management_system.sql` into it.
3. Open the `Restaurant Mangement System` folder in your IDE. The MySQL connector `.jar` is included, so add it to the classpath if your IDE does not.
4. Run `src/Main.java`.

The app connects as `root` with no password, which is the XAMPP default. You can change that in `src/Model/DataBaseConnection.java`.

Sample accounts, both with the password `pass`:

| Role | Email |
|---|---|
| Admin | admin@example.com |
| Chef | chef@example.com |

This is a learning project: passwords are stored as plain text, so don't use it with real accounts.

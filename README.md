# Final Project: The Clean Code & Automation Cycle

This project demonstrates the identification, implementation, and resolution of **10 Code Smells** within a Java Web Application, alongside automated **Selenium** validation.

## 1. Bloaters
**Smell 1: Large Class**  
*Before*: `App.java` handled the HTTP server, routing, HTML generation, and business logic.  
*Refactoring*: Extracted into `AppServer`, `IndexHandler`, and `AddHandler` (IntelliJ: *Extract Class*).

**Smell 2: Long Method**  
*Before*: The `handle` method in `App.java` contained the entire application's logic.  
*Refactoring*: Split into separate handler classes for each route, making methods small and focused (IntelliJ: *Extract Method*).

## 2. Object-Orientation Abusers
**Smell 3: Switch Statements**  
*Before*: `calculateDiscount()` used a switch statement on user types.  
*Refactoring*: Created an abstract `User` class with `Admin` and `NormalUser` subclasses, leveraging polymorphism for `calculateDiscount()` (IntelliJ: *Replace Conditional with Polymorphism*).

**Smell 4: Temporary Fields**  
*Before*: `tempRequestPath` and `tempRequestTime` were stored as instance variables but only used within a single HTTP request context.  
*Refactoring*: Removed them, relying purely on method scope parameters within handlers.

## 3. Change Preventers
**Smell 5: Divergent Change**  
*Before*: `User.java` handled data, logging, and HTML rendering. Any change to these forced modification of the same class.  
*Refactoring*: Extracted HTML logic to `HtmlTemplate` and logging to `AppLogger` (IntelliJ: *Extract Class / Move Method*).

**Smell 6: Shotgun Surgery**  
*Before*: `LOG_PREFIX` was scattered across `App.java` and `User.java`. Modifying it required updates in multiple files.  
*Refactoring*: Centralized logging via `AppLogger` (IntelliJ: *Extract Constant / Move*).

## 4. Dispensables
**Smell 7: Duplicate Code**  
*Before*: `renderHeaderAdmin()` and `renderHeaderUser()` were 90% identical.  
*Refactoring*: Consolidated into `HtmlTemplate.renderHeader(String title)` (IntelliJ: *Extract Method with Parameters*).

**Smell 8: Dead Code**  
*Before*: `unusedMethod()` in `App.java` was never called.  
*Refactoring*: Safely deleted the method (IntelliJ: *Safe Delete*).

## 5. Couplers
**Smell 9: Feature Envy**  
*Before*: `App.getUserDetails()` formatted the User's properties instead of letting the User do it.  
*Refactoring*: Moved the logic into `User.getDetails()` (IntelliJ: *Move Method*).

**Smell 10: Inappropriate Intimacy**  
*Before*: External classes accessed public properties of `User` directly (`newUser.name = ...`).  
*Refactoring*: Made fields private and encapsulated initialization via constructors and getters (IntelliJ: *Encapsulate Fields*).

## Test Suite
Automated validation is provided via Selenium WebDriver testing the HTTP UI flow, found in `src/test/java/com/cleancode/AppTest.java`.

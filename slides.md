# The Clean Code & Automation Cycle

---

## The Problem: The 10 Code Smells
Our initial application suffered from significant design flaws, making it rigid, fragile, and hard to read.
- Large Class & Long Method
- Temporary Fields & Switch Statements
- Divergent Change & Shotgun Surgery
- Duplicate Code & Dead Code
- Feature Envy & Inappropriate Intimacy

---

## 1. Fixing Bloaters
**Large Class & Long Method**
*Before:* `App.java` was a monolith handling server creation, routing, and HTML rendering.
*After:* Extracted `AppServer` and route-specific `Handlers`.
*IntelliJ Shortcut:* `Ctrl + Alt + M` (Extract Method) / `F6` (Move).

---

## 2. Fixing OO Abusers
**Switch Statements -> Polymorphism**
*Before:* `calculateDiscount` used `switch(user.type)`
*After:* Abstract `User` class with subclasses `Admin` and `NormalUser` overriding `calculateDiscount()`.
*IntelliJ Action:* Replace Conditional with Polymorphism.

---

## 3. Fixing Change Preventers
**Divergent Change & Shotgun Surgery**
*Before:* `LOG_PREFIX` duplicated. `User.java` formatted its own HTML.
*After:* Centralized `AppLogger` and `HtmlTemplate` class. Single source of truth.

---

## 4. Fixing Dispensables
**Duplicate Code & Dead Code**
*Before:* Two identical HTML header methods. `unusedMethod()` lurking.
*After:* Parameterized `renderHeader(title)` method. Safe deletion of dead code.
*IntelliJ Shortcut:* `Alt + Delete` (Safe Delete).

---

## 5. Fixing Couplers
**Inappropriate Intimacy & Feature Envy**
*Before:* Direct access to `user.name`. `App` formatting user details.
*After:* Encapsulated properties. Logic moved to `User.getDetails()`.
*IntelliJ Shortcut:* Refactor -> Encapsulate Fields.

---

## Automation Validation
- Added **Selenium WebDriver** suite.
- Simulates user submitting the form to add a user.
- Asserts that correct data and polymorphic discounts are displayed!

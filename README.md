# Legacy Online Store — Code Reengineering Final Project

This is a legacy Java codebase for an online store. Your task is to identify the code smells, write a safety net of tests, refactor the codebase, and implement a new feature, all without breaking existing behavior.

---

## 1. Project Overview

**Domain:** A simple online store that handles customers, products, orders, payments, shipping, invoicing, and reporting.

**Codebase Statistics:**
- ~1,500 lines of code across 16 Java files
- Single Maven module
- JUnit 5 already configured in `pom.xml`
- No tests exist yet — you will write them all

The codebase contains smells from every category covered in the course material:

| Category (Fowler) | Category (Suryanarayana) |
|---|---|
| Bloaters | Abstraction Smells |
| Dispensables | Encapsulation Smells |
| Couplers | Modularization Smells |
| OO Abusers | Hierarchy Smells |
| Change Preventers | |

Your job is to find them, categorize them, and refactor them safely.

---

## 2. Project Structure

```
legacy-store/
├── pom.xml                              # Maven config with JUnit 5
├── README.md                            # This file
├── NEW_FEATURE_SPEC.md                  # The new feature requirements
├── .gitignore
└── src/
    ├── main/java/com/binus/legacystore/
    │   ├── BaseNotifier.java
    │   ├── Customer.java
    │   ├── DiscountCalculator.java
    │   ├── EmailService.java
    │   ├── InventoryManager.java
    │   ├── Invoice.java
    │   ├── Logger.java
    │   ├── Main.java                    # Demo driver (run this to see it work)
    │   ├── Order.java
    │   ├── OrderItem.java
    │   ├── OrderManager.java
    │   ├── PaymentProcessor.java
    │   ├── Product.java
    │   ├── ReportGenerator.java
    │   ├── ShippingCalculator.java
    │   └── SystemConstants.java
    └── test/java/com/binus/legacystore/
        └── (empty — your tests go here)
```

---

## 3. Getting Started

### Prerequisites
- JDK 17 or later
- Maven 3.6+
- An IDE with Java support (IntelliJ IDEA recommended)

> Additional tools (such as IDE refactoring features, static analysis, or coverage measurement) may be introduced by your lecturer during the semester. Follow the course schedule for guidance on which tools to apply at each stage.

### Build & Run
```bash
mvn clean compile               # Compile
mvn exec:java -Dexec.mainClass="com.binus.legacystore.Main"   # Run the demo
mvn test                        # Run tests (none yet — add yours)
```

---

## 4. What You Need to Deliver

Follow the assessment rubric in your course materials. The deliverables are:

1. **Initial Analysis** (Chapter 1 of report)
   - List every code smell you found, categorized per the Fowler and Suryanarayana taxonomies.
   - Provide supporting evidence (e.g., screenshots, code snippets, complexity numbers).

2. **Safety Net** (Chapter 2)
   - Write characterization tests in `src/test/java/...` for at least the critical behaviors of `OrderManager.createOrder`, `Invoice.generateInvoice`, and `PaymentProcessor.processPayment`.
   - Ensure adequate test coverage on the modules you will refactor.

3. **Refactoring Execution** (Chapter 3)
   - Apply at least 5 distinct refactoring techniques from different categories. Suggested ones (not exhaustive):
     - Extract Method (break up `createOrder`)
     - Move Method (move feature-envious code to where the data lives)
     - Replace Conditional with Polymorphism (the switch-on-customerType chain)
     - Replace Type Code with State/Strategy
     - Extract Class (break up the large class)
     - Encapsulate Field (public fields → private + accessors)
     - Replace Magic Number with Symbolic Constant
     - Replace Inheritance with Delegation
   - Document each refactoring with before/after code snippets.
   - Run tests after every refactoring.

4. **Restructuring with Design Patterns** (Chapter 4)
   - Apply at least 2 design patterns. Good fits for this codebase:
     - **Strategy** — payment methods, shipping methods, discount policies
     - **Factory Method** — creating customer types or payment processors
     - **Template Method** — invoice/receipt/report generation share structure
     - **State** — order status transitions
   - Include UML class diagrams (before vs after).

5. **New Feature Implementation** (Chapter 5)
   - See `NEW_FEATURE_SPEC.md` for the requirement.
   - Implement using strict TDD (Red → Green → Refactor).
   - Show the test failing, then passing, then refactored.

6. **Reflection & Comparison** (Chapter 6)
   - Before vs after comparison: method length, class size, coupling, number of code smells.
   - Reflect on trade-offs and what you would do differently.

---

## 5. Submission

Each group submits via LMS:
- **Report.pdf** (max 20 pages)
- **source-code.zip** — your final refactored codebase, including:
  - The original codebase preserved in branch `legacy-original`
  - The refactored codebase on branch `main`
  - The test suite
  - Full Git commit history (small, atomic commits showing your refactoring steps)
- **demo.mp4** (max 7 minutes)

---

## 6. Tips for Success

- Read the code before reading the smells doc. Form your own opinion first, then validate.
- Never refactor without a test. That is the entire point of Chapter 2.
- Make small, atomic commits. "Extract calculateCustomerDiscount method" is one commit. Don't bundle multiple refactorings.
- Run `mvn test` after every change. If a test breaks, you broke behavior. Undo and try again.
- Don't try to fix everything. Pick the highest-impact smells. Quality of refactoring beats quantity.
- Defend your decisions. Sometimes the "smell" is actually intentional or the cure is worse than the disease. Articulate why.

Good luck.

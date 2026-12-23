# NEW FEATURE SPECIFICATION
## Customer Loyalty Points Program

The marketing team has asked you to add a Loyalty Points system. This is your "Implementing New Features" deliverable. You must implement this using strict Test-Driven Development (Red-Green-Refactor).

---

## 1. Business Rules

### 1.1 Earning Points
Every paid order earns the customer loyalty points. The earning rate depends on the customer type:

| Customer Type | Earning Rate |
|---|---|
| REGULAR | 1 point per Rp 10,000 spent (subtotal before tax/shipping) |
| MEMBER | 1.5 points per Rp 10,000 spent |
| VIP | 2 points per Rp 10,000 spent |
| CORPORATE | 1.2 points per Rp 10,000 spent |

**Rounding rule:** points earned are rounded down to the nearest whole point.

**Examples:**
- A REGULAR customer with a Rp 125,000 subtotal earns `floor(125,000 / 10,000 * 1) = 12` points.
- A VIP customer with a Rp 1,250,000 subtotal earns `floor(1,250,000 / 10,000 * 2) = 250` points.

### 1.2 Redeeming Points
- Customers may redeem points as a discount on a new order.
- Conversion rate: 100 points = Rp 10,000 discount.
- Maximum redemption per order: 50% of the order subtotal, rounded down to the nearest 100 points.
- Redeemed points are deducted from the customer's balance immediately upon successful order creation.
- If the order fails (payment declined, no stock, etc.), the points must be restored.

**Example:** A customer with 1,500 points placing a Rp 200,000 subtotal order may redeem at most `floor((200,000 * 0.5) / 10,000) * 100 = 1,000 points` for a Rp 100,000 discount.

### 1.3 Cancellation
- If an order is cancelled, the points earned from that order must be revoked from the customer's balance.
- Points redeemed on that order must be restored.

### 1.4 Special Promotion: Double Points Days
- The system must support a "double points" flag that, when active, doubles the earning rate for all customer types.
- For simplicity, this is a single global toggle on the system (no date range needed).

---

## 2. Functional Requirements

| ID | Requirement |
|---|---|
| FR-1 | Each Customer has a `loyaltyPoints` balance (starts at 0). |
| FR-2 | When an order is paid successfully, points are awarded based on subtotal and customer type. |
| FR-3 | Points awarded must respect the "double points" toggle. |
| FR-4 | When creating an order, the customer may specify `pointsToRedeem`. The system must validate the redemption against the maximum allowed and the customer's current balance. |
| FR-5 | The discount from redeemed points is applied in addition to any customer-type discount and coupon. |
| FR-6 | The Invoice must display points earned and points redeemed for the order. |
| FR-7 | When an order is cancelled, points earned are revoked and points redeemed are restored. |
| FR-8 | A new "Loyalty Report" must be addable to `ReportGenerator`, showing each active customer's points balance, total points earned lifetime, and total points redeemed lifetime. |

---

## 3. Hints

Implementing this feature on the un-refactored codebase will be painful. You will need to modify:
- `OrderManager.createOrder` (already very long)
- `OrderManager.cancelOrder`
- `Customer` (add fields)
- `Invoice.generateInvoice`
- `DiscountCalculator` (add redemption discount)
- `ReportGenerator` (add new report)
- Possibly `Main.java` for demo purposes

This is intentional — it is the point of the refactoring. After applying:
- Strategy pattern for customer-type-dependent logic (earning rate),
- Encapsulation of points logic in a dedicated component (e.g., `LoyaltyManager` or `PointsAccount`),
- Decomposition of the long `createOrder` method,

...adding this feature should be localized and easy instead of scattered across many classes.

---

## 4. TDD Workflow Expected

For each functional requirement, your Git history must show:
1. **Red:** A failing test that captures the requirement.
2. **Green:** Minimal code to make the test pass.
3. **Refactor:** Clean up the code while keeping the test green.

In your report (Chapter 5), include at least 3 examples of the Red-Green-Refactor cycle for this feature.

---

## 5. Out of Scope

To keep the project manageable, you do not need to implement:
- Persistence (databases) — in-memory only is fine.
- Concurrent access / thread safety.
- A real expiry mechanism (a comment noting "would expire after 1 year in production" is enough).
- A UI for redemption — your tests and Main demo are sufficient.
- Network calls to a real payment gateway.

---

## 6. Acceptance

You will demo at least the following scenarios in your video:
1. A MEMBER places an order; their points balance increases correctly.
2. The customer redeems some points on a subsequent order; the discount is applied; the balance decreases.
3. An order is cancelled; points are reversed correctly.
4. Toggle double points and place an order; points awarded are doubled.
5. Generate the new Loyalty Report.

Good luck.

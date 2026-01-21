# Strategy Pattern — When and How to Use It

Use the Strategy Pattern when you have interchangeable algorithms or behaviors that perform the same job but in different ways. It helps remove large if–else / switch blocks, lets you add new behavior without changing existing code, and allows behavior to change at runtime.

## Use it when (all or most are true)
- You have multiple algorithms / behaviors.
- They do the same job but in different ways.
- Your code currently uses if–else / switch based on type.
- You want to add new behaviors without modifying existing code.
- The behavior may change at runtime.

## Real-world use cases (very common in industry)

1) Payment systems (MOST COMMON)
- Bad: long branching by payment type:
```java
if (paymentType.equals("CARD")) { ... }
else if (paymentType.equals("UPI")) { ... }
else if (paymentType.equals("NETBANKING")) { ... }
```
- Good: Strategy Pattern
  - Strategies: `CardPayment`, `UpiPayment`, `NetBankingPayment`
  - Use case: Amazon, Flipkart, Razorpay, Stripe, Paytm

2) Sorting logic (classic example)
- `Collections.sort(list, comparator);`
- `Comparator` is a Strategy — different strategies: sort by name, age, salary, selected at runtime.

3) Discount / Pricing rules
- Different discount strategies: `FestivalDiscountStrategy`, `PremiumDiscountStrategy`, `FirstTimeUserDiscountStrategy`, `NoDiscountStrategy`.
- Avoid checking many flags (`if (user.isPremium()) ... if (isFestival()) ...`).

4) Authentication / Authorization
- Strategies: JWT, OAuth, API Key, Session-based.
- Example: `AuthStrategy auth = new JwtAuthStrategy(); auth.authenticate(request);`
- Note: frameworks like Spring Security use this pattern

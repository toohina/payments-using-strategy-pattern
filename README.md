# What is Strategy Pattern?
The Strategy Pattern is a behavioral design pattern that lets you define a family of interchangeable algorithms, encapsulate each one in its own class, and use them at runtime, allowing an object's behavior to change without altering the object itself. It separates the varying algorithm from the client that uses it, promoting flexibility, reducing code duplication (like long if/else blocks), and enabling dynamic swapping of strategies (e.g., different sorting, payment, or validation methods). 
We see the principle of choosing composition over inheritance here. (HAS-A relationship)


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
- Note: frameworks like Spring Security use this pattern internally.

5) Compression / Encryption
- Compression strategies: ZIP, RAR, GZIP.
- Encryption strategies: AES, RSA.
- Same interface, different implementations.

6) Game behavior (movement / attack logic)
- Movement strategies: Walk, Fly, Jump.
- Change behavior at runtime: `player.setMoveStrategy(new FlyStrategy());`

7) Logging frameworks
- Output strategies: Console, File, Cloud (ELK, Datadog).
- Same `log()` method, different destinations.

## When NOT to use Strategy Pattern
Don’t use it if:
- Only 1 or 2 behaviors and unlikely to change.
- Behavior will never change at runtime.
- It would be overengineering for a small problem.

## Quick example (Java-like)

Before (if-else):
```java
void pay(PaymentRequest r) {
  if (r.type == CARD) { processCard(r); }
  else if (r.type == UPI) { processUpi(r); }
  else if (r.type == NETBANKING) { processNetbanking(r); }
}
```

After (Strategy):
```java
interface PaymentStrategy {
  void pay(PaymentRequest r);
}

class CardPayment implements PaymentStrategy { public void pay(PaymentRequest r) { /* ... */ } }
class UpiPayment implements PaymentStrategy { public void pay(PaymentRequest r) { /* ... */ } }

class PaymentContext {
  private PaymentStrategy strategy;
  public PaymentContext(PaymentStrategy s) { this.strategy = s; }
  public void pay(PaymentRequest r) { strategy.pay(r); }
}
```
Usage:
```java
PaymentContext ctx = new PaymentContext(new CardPayment());
ctx.pay(request);

// or switch at runtime
ctx.setStrategy(new UpiPayment());
ctx.pay(request);
```

## Short checklist to remember
- If you’re writing if–else based on behavior → think Strategy Pattern.
- Prefer Strategy when behaviors are likely to grow, vary, or be selected at runtime.

One-line rule
- If you’re writing if-else based on behavior → think Strategy Pattern.

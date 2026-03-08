# Coupon Management API - Monk Commerce Task

## Overview

This project implements a REST API for managing and applying discount coupons in an e-commerce system.

Supported coupon types:

* Cart-wise
* Product-wise
* Buy X Get Y (BxGy)

The application is built using **Spring Boot (Java 17)** and uses the **Strategy Pattern** so new coupon types can be added easily without modifying existing logic.

---

## Implemented Cases

**Cart-wise**

* Applies discount if cart total exceeds a threshold.
  Example: cart > 100 -> 10% discount.

**Product-wise**

* Applies discount to a specific product if present in the cart.

**BxGy**

* Buy products from a defined set and get another product free.
* Supports repetition limits and multiple qualifying items.

**APIs**

* `/coupons` - CRUD operations for coupons
* `/applicable-coupons` - returns all coupons applicable to a cart
* `/apply-coupon/{id}` - applies a selected coupon and returns updated cart

---

## Unimplemented Cases

Considered but not implemented due to time constraints:

* Coupon stacking (multiple coupons together)
* Tiered discounts (spend X → discount Y)
* User-specific coupons
* Payment method restrictions
* Coupon usage limits

---

## Limitations

* Only one coupon can be applied at a time.
* Uses `double` for calculations (BigDecimal preferred for production).
* Coupon usage tracking not implemented.

---

## Assumptions

* Cart is provided in the request and not stored.
* Product prices are included in the request.
* Client decides which coupon to apply if multiple are applicable.

---

## Run the Project

Requirements:

* Java 17
* Maven

```bash
mvn spring-boot:run
```

Server runs at:

```
http://localhost:8080
```

---

## Development Note

GitHub Copilot was occasionally used for boilerplate assistance during development, while the overall design and coupon logic was implemented manually.

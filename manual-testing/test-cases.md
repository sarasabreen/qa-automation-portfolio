# Test Cases — SauceDemo

| ID | Module | Title | Steps | Expected Result | Priority |
|---|---|---|---|---|---|
| TC-01 | Login | Valid standard user login | Open site; enter `standard_user` / `secret_sauce`; click Login | Redirected to Products page (`inventory.html`) | High |
| TC-02 | Login | Invalid password | Enter valid username and wrong password; click Login | Error: "Username and password do not match…" | High |
| TC-03 | Login | Empty credentials | Leave username and password blank; click Login | Error: "Username is required" | Medium |
| TC-04 | Login | Locked-out user | Enter `locked_out_user` / `secret_sauce`; click Login | Error: "Sorry, this user has been locked out." | High |
| TC-05 | Inventory | Product list loads | Login as standard user | Six products with name, price, image and Add to Cart button | High |
| TC-06 | Inventory | Sort by price low to high | Select "Price (low to high)" | Prices displayed in ascending order | Medium |
| TC-07 | Inventory | Sort by price high to low | Select "Price (high to low)" | Prices displayed in descending order | Medium |
| TC-08 | Inventory | Sort by name Z to A | Select "Name (Z to A)" | Product names sorted reverse alphabetically | Medium |
| TC-09 | Inventory | Add one product | Click Add to Cart on first product | Button changes to Remove; cart badge shows 1 | High |
| TC-10 | Inventory | Add multiple products | Add two different products | Cart badge shows 2 | Medium |
| TC-11 | Inventory | Remove product from inventory | Add product, then click Remove | Cart badge decreases; button returns to Add to Cart | Medium |
| TC-12 | Cart | Cart shows added product | Add product; open cart | Product name, price and quantity shown in cart | High |
| TC-13 | Cart | Remove product from cart | Open cart; click Remove on item | Item removed; cart becomes empty | Medium |
| TC-14 | Cart | Continue shopping | Open cart; click Continue Shopping | Return to Products page; cart retained | Low |
| TC-15 | Checkout | Missing first name | Cart → Checkout; leave first name blank; Continue | Error: "Error: First Name is required" | High |
| TC-16 | Checkout | Missing postal code | Fill names, leave postal code blank; Continue | Error: "Error: Postal Code is required" | Medium |
| TC-17 | Checkout | Order overview | Fill valid first name, last name, postal code; Continue | Overview shows payment, shipping and item total | High |
| TC-18 | Checkout | Complete order | Continue to overview; click Finish | Confirmation: "Thank you for your order!" | High |
| TC-19 | Checkout | Cancel checkout | On overview, click Cancel | Return to Products page; cart retained | Low |
| TC-20 | UI | Browser compatibility | Run smoke flow on Chrome and Firefox | Core flow behaves consistently in both browsers | Medium |

Feature: Cart Module

Scenario: Add Vivo phone to cart
  Given Launch Amazon application cart
  When Search for a "VIVO T4x" to add to cart
  Then Verify Add product to cart

Scenario: Verify Vivo phone added to cart successfully
  Given Launch Amazon application cart
  When Search for a "VIVO T4x" to add to cart
  Then Verify product added to cart successfully
       
Scenario: Remove Vivo phone from cart
  Given Launch Amazon application cart
  When Click remove product from cart
  Then Verify Remove product from cart
     
Scenario: Verify cart is empty after removal
  Given Launch Amazon application cart
  When Click remove product from cart
  Then Verify cart is empty after removal
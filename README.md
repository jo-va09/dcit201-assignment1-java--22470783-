# dcit201-assignment1-java--22470783-
Kingsley Basoah Sarpong
22470783
# Mobile Money Wallet System

## Project Description

This project demonstrates the concept of encapsulation
in Java by creating a simple mobile money wallet system.

The system allows users to deposit, withdraw and transfer
money securely.

## Why there is no setBalance()

The class does not have a setBalance() method because
the balance should not be changed directly from outside
the class.

All balance changes must happen through deposit(),
withdraw() and transfer() methods.

These methods check the rules before allowing any
transaction.

This prevents unauthorized or incorrect changes to
the wallet balance.

## Why there is no getPin()

There is no getPin() method because the PIN is private
and confidential.

Allowing other classes to read the PIN could expose
the user's security information.

The PIN is only accessed internally when checking
whether a transaction or PIN change is authorized.

## What could go wrong if balance were public?

If the balance were public, any other class could
change it directly without following the wallet rules.

For example:

wallet.balance = 1000000;

This could allow unauthorized money creation,
incorrect balances and financial fraud.

Keeping the balance private protects the wallet
and ensures that all transactions follow the
required conditions.

## Conclusion

Encapsulation helps protect sensitive data by making
fields private and allowing controlled access through
public methods.

This makes the Mobile Money Wallet system more secure
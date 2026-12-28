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


# Transport Company Vehicle Management System

## Project Description

This project demonstrates inheritance and polymorphism
in Java using a transport company that operates Trotros,
Taxis, Intercity Buses and VIP Buses.

The Vehicle class contains common properties and methods
that are inherited by the different vehicle types.

## Class Hierarchy

                 Vehicle
                    |
          -----------------------
          |          |          |
        Trotro      Taxi    IntercityBus
                                |
                              VipBus

## Explanation of Inheritance

Inheritance allows a subclass to acquire properties
and methods from a parent class.

In this project:

- Trotro extends Vehicle.
- Taxi extends Vehicle.
- IntercityBus extends Vehicle.
- VipBus extends IntercityBus.

This reduces code repetition because common vehicle
properties are written once in the Vehicle class.

## Explanation of Polymorphism

Polymorphism allows different objects to respond
differently to the same method call.

In this project, all vehicle objects are stored in
a Vehicle array.

When calculateFare() is called, Java executes the
appropriate version of the method depending on the
actual vehicle object.

## Why super() is used

The super() keyword calls the constructor of the
parent class.

It allows subclasses to initialize the common
properties inherited from their parent classes.

## Attempt to Override getRegistrationNumber()

The getRegistrationNumber() method in Vehicle is
declared using the final keyword.

Attempting to override it in Taxi:

@Override
public String getRegistrationNumber() {
    return "Taxi Registration";
}

## Compiler Error

Typical compiler error:

getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle

overridden method is final

## Explanation of the Error

The final keyword prevents a method from being
overridden by subclasses.

Since getRegistrationNumber() is declared final
in Vehicle, Taxi cannot provide another implementation
of that method.

This protects the original implementation and ensures
that subclasses use the inherited method.

## Conclusion

This project demonstrates inheritance, polymorphism,
method overriding, constructor inheritance and the
use of the super keyword in Java.

These concepts help programmers write reusable,
organized and maintainable code.
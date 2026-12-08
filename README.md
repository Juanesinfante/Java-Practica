# Java OOP practice: library and gym

Two small domain models I wrote to practise object-oriented design in Java. Each one has a `main` class that runs a short scenario in the console.

## Library (`src/Biblioteca`)

A library that lends books and magazines to students and professors.

- `Usuario` is abstract; `Estudiante` and `Profesor` decide how many items they may borrow.
- `Materiales` is abstract; `Libro` and `Revistas` each define how many days they can be lent, which sets the loan's return date.
- Loans fail with custom checked exceptions: `MaterialNoDisponibleException` when the item is already lent and `ExcesoMaterialesPrestadosException` when the user has reached their limit.
- Reminders go through a `Notificaciones` interface with email and SMS implementations, so a user can be notified without the library knowing the channel.
- The library exposes its users, materials and loans as unmodifiable lists.

Run `Biblioteca.Ejecutable.MainB`.

## Gym (`src/Gym`)

A gym with members, memberships and lockers.

- `StandardMembership` and `PremiumMembership` extend `Membership`; the premium plan overrides the monthly fee to add its extra charge.
- The gym creates its lockers when it opens and keeps a list of registered members.
- Check-in is refused with `AccesDeniedException` when a member has no active membership.

Run `Gym.MainG`.

## Concepts practised

Abstract classes, interfaces, inheritance and polymorphism, encapsulation, custom exceptions and the Java Collections API.

## Run it locally

Open the folder in IntelliJ IDEA with a recent JDK and run either main class.

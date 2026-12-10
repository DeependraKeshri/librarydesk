## Book — invariants

### 1. Field invariants

A Book object must satisfy the following rules throughout its lifetime.
Field --> Invariant
bookId --> Must be greater than zero.
isbn --> Must not be null, empty or blank.
title --> Must not be null, empty or blank.
author --> Must not be null, empty or blank.
totalCopies --> Must be greater than or equal to zero.
availableCopies --> Must be greater than or equal to zero and must not exceed totalCopies.
These invariants must be maintained during object creation and after every operation that modifies the object's state.

### 2. Immutable fields

The following fields will be declared private final:
bookId
isbn
title
author
totalCopies
The bookId represents the identity of a Book object and should not change after its creation.
The isbn, title and author represent the book's identifying and descriptive information. For the current requirements, modification of this information is not required.
The totalCopies field represents the total number of copies owned by the library. Borrowing and returning books do not change this value.
The final keyword prevents these fields from being reassigned after initialization.
The availableCopies field will remain mutable because its value changes whenever books are borrowed or returned.

### 3. Controlled state modification

The availableCopies field should not have a public setter because uncontrolled modification can violate its invariants.
It should only be modified through the controlled methods borrowBook() and returnBook() after object creation.
Both methods must validate the requested quantity before modifying the object's state.
If an invalid operation is attempted, the method must reject the request by throwing an appropriate exception, and the original state of the object must remain unchanged.

### 4. Constructor safety

A default no-argument constructor is unsuitable for the current Book design because, without explicit field initialization, Java initializes the instance fields with the following default values:

bookId = 0
isbn = null
title = null
author = null
totalCopies = 0
availableCopies = 0
These values violate the invariants of bookId, isbn, title and author.
The current Book class already defines a parameterized constructor. Therefore, Java does not automatically provide a default no-argument constructor, and calling new Book() produces a compilation error.
The parameterized constructor must validate all supplied arguments before completing object creation. If any argument violates an invariant, the constructor must reject it by throwing an IllegalArgumentException.
This ensures that every successfully constructed Book object begins its lifetime in a valid state.

### 5. Design decisions

The totalCopies field will be declared final because borrowing and returning books do not change the total number of copies owned by the library.
Inventory expansion, inventory reduction and metadata modification are not part of the current requirements. Therefore, methods for these operations will not be introduced at this stage.
Unnecessary setters will not be provided because they increase the possibility of uncontrolled state modification and introduce functionality that is not currently required.
This follows the YAGNI (You Aren't Gonna Need It) principle and keeps the Book class simple, predictable and safe.
These design decisions can be reconsidered if future business requirements introduce inventory management or metadata modification.

## Book — Exception handling and state protection

### 1. IllegalArgumentException vs IllegalStateException

`IllegalArgumentException` is thrown when an invalid argument is passed to a method.

For example, `borrowBook(-3)` is an invalid argument because the borrowing quantity must always be greater than zero. A negative borrowing quantity is invalid regardless of the number of available copies.
`IllegalStateException` is thrown when an operation cannot be performed because of the object's current state.
For example, `borrowBook(100)` when only 7 copies are available is an invalid operation in the current state. Although 100 is a positive and valid quantity, the Book does not have sufficient available copies.

Therefore:
- `borrowBook(-3)` throws `IllegalArgumentException`.
- `borrowBook(100)` with 7 available copies throws `IllegalStateException`.


### 2. Validation before state modification

The `borrowBook()` method validates all conditions before modifying the `availableCopies` field.
If validation fails, the method throws an appropriate exception without modifying the object's original state.
If this process is reversed, the available copies would be modified before validation.

For example, if 100 copies are requested when only 7 are available:
`availableCopies = 7 - 100 = -93`
This violates the invariant that available copies must never be negative.
Throwing or catching an exception does not automatically restore the previous value.
Therefore, validation must occur before state modification to ensure that an invalid operation does not corrupt the Book object.

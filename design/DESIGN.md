## Book — invariants

### 1. Field invariants
Document the validity rules for all six fields.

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
List the fields declared final and explain why they should not change after object creation.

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
Explain why availableCopies should not have a setter and how borrowBook() and returnBook() protect its state.

The availableCopies field should not have a public setter because uncontrolled modification can violate its invariants.
It should only be modified through the controlled methods borrowBook() and returnBook() after object creation.
Both methods must validate the requested quantity before modifying the object's state.
If an invalid operation is attempted, the method must reject the request by throwing an appropriate exception, and the original state of the object must remain unchanged.

### 4. Constructor safety
Explain why a default no-argument constructor is unsuitable and how a validated parameterized constructor ensures valid object creation.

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
Explain why totalCopies remains fixed for the current requirements and why unnecessary setters are not provided.

The totalCopies field will be declared final because borrowing and returning books do not change the total number of copies owned by the library.
Inventory expansion, inventory reduction and metadata modification are not part of the current requirements. Therefore, methods for these operations will not be introduced at this stage.
Unnecessary setters will not be provided because they increase the possibility of uncontrolled state modification and introduce functionality that is not currently required.
This follows the YAGNI (You Aren't Gonna Need It) principle and keeps the Book class simple, predictable and safe.
These design decisions can be reconsidered if future business requirements introduce inventory management or metadata modification.

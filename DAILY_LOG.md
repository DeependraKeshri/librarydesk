# Daily Learning Log

## Day 4 — 10 December 2026

### M02 — Issue #6: Predict, then verify, the boundary cases

- Branch: `feature/oop-fundamentals`
- Pull request: #1
- Issue: #6
- Actual learning hours: To be recorded
- Status: All ten boundary tests passed; commit and push pending.

### Objective

Verify that the Book object maintains its invariants during successful and rejected operations, especially at boundary values.

### Initial state

- Total copies: 10
- Available copies: 7
- Borrowed copies: 3

Operations 1–7 are sequential and use the same Book object. Operations 8–10 are independent constructor tests. A rejected operation must not modify the existing object's state.

### Original predictions vs actual results

| # | Action | Original expected result | Actual result | Predicted available | Actual available after |
|---|---|---|---|---|---|
| 1 | `borrowBook(7)` | Success | Success | 0 | 0 |
| 2 | `borrowBook(1)` | IllegalStateException | IllegalStateException | 0 | 0 |
| 3 | `borrowBook(0)` | IllegalArgumentException | IllegalArgumentException | 0 | 0 |
| 4 | `borrowBook(-1)` | IllegalArgumentException | IllegalArgumentException | 0 | 0 |
| 5 | `returnBook(3)` | IllegalStateException | Success | 0 | 3 |
| 6 | `returnBook(4)` | IllegalStateException | Success | 0 | 7 |
| 7 | `returnBook(-2)` | IllegalArgumentException | IllegalArgumentException | 0 | 7 |
| 8 | Constructor: total 10, available 12 | IllegalStateException | IllegalArgumentException | N/A | N/A |
| 9 | Constructor: total -5 | IllegalArgumentException | IllegalArgumentException | N/A | N/A |
| 10 | Constructor: blank title | IllegalArgumentException | IllegalArgumentException | N/A | N/A |

N/A indicates that no Book object was successfully constructed.

### Revised predictions after conceptual review (before execution)

| # | Action | Revised expected result | Predicted available after |
|---|---|---|---|
| 1 | `borrowBook(7)` | Success | 0 |
| 2 | `borrowBook(1)` | IllegalStateException | 0 |
| 3 | `borrowBook(0)` | IllegalArgumentException | 0 |
| 4 | `borrowBook(-1)` | IllegalArgumentException | 0 |
| 5 | `returnBook(3)` | Success | 3 |
| 6 | `returnBook(4)` | Success | 7 |
| 7 | `returnBook(-2)` | IllegalArgumentException | 7 |
| 8 | Constructor: total 10, available 12 | IllegalArgumentException | N/A |
| 9 | Constructor: total -5 | IllegalArgumentException | N/A |
| 10 | Constructor: blank title | IllegalArgumentException | N/A |

### Actual execution evidence

Command executed:

```bash
javac kata/Book.java kata/Library.java && java kata.Library
```

Boundary test output:

```text
Test 1: borrowBook(7)
Success
Available copies: 0

Test 2: borrowBook(1)
IllegalStateException
Insufficient available copies
Available copies: 0

Test 3: borrowBook(0)
IllegalArgumentException
Quantity must be positive
Available copies: 0

Test 4: borrowBook(-1)
IllegalArgumentException
Quantity must be positive
Available copies: 0

Test 5: returnBook(3)
Success
Available copies: 3

Test 6: returnBook(4)
Success
Available copies: 7

Test 7: returnBook(-2)
IllegalArgumentException
Quantity must be positive
Available copies: 7

Test 8: Constructor: totalCopies = 10, availableCopies = 12
IllegalArgumentException
Available copies must be between zero and total copies

Test 9: Constructor: totalCopies = -5
IllegalArgumentException
Total copies cannot be negative

Test 10: Constructor: blank title
IllegalArgumentException
title of book cannot be Null, empty or blank

Program completed successfully
```

### Expected vs actual — mismatch analysis

#### Test 5: returnBook(3)

My original prediction was incorrect because I mistakenly read `returnBook()` as `borrowBook()`.

Returning books increases the number of available copies. The operation succeeded, and available copies increased from 0 to 3.

Correction: My expectation was incorrect, not the Book implementation.

#### Test 6: returnBook(4)

My original prediction was incorrect for the same reason as Test 5.

Returning four copies was valid because sufficient borrowed copies existed. Available copies increased from 3 to 7.

Correction: My expectation was incorrect, not the Book implementation.

#### Test 7: returnBook(-2)

I correctly predicted `IllegalArgumentException`, but my original prediction for available copies was incorrect because of the mistakes in Tests 5 and 6.

The rejected operation preserved the existing value of 7.

Correction: My state prediction was incorrect, not the Book implementation.

#### Test 8: Constructor with total 10 and available 12

I originally predicted `IllegalStateException` because I did not carefully distinguish constructor argument validation from an operation that cannot be performed in the current object state.

The correct exception is `IllegalArgumentException` because the supplied constructor arguments violate an invariant.

Correction: My original exception prediction was incorrect.

#### Initial execution discrepancy

During the initial execution, Test 8 did not display the expected exception.

I reviewed the constructor test, saved the source files and recompiled the program. Both subsequent executions through VS Code and the terminal produced the expected exception.

The exact cause of the initial discrepancy was not established. No changes to the Book validation logic were required.

### Final execution summary

- Total boundary tests: 10
- Tests passed in final execution: 10
- Tests failed in final execution: 0
- Original operation and exception predictions matched: 7/10
- Original complete predictions, including available copies, matched: 6/10
- Revised predictions matched: 10/10
- Book invariants were maintained throughout the sequential tests.
- Invalid constructor arguments were rejected.
- No changes to the Book validation logic were required.

### Key learning

- Sequential operations depend on the state left by previous operations.
- Borrowing decreases available copies, while returning increases them.
- Invalid operations must preserve the original object state.
- Constructor validation prevents the successful creation of invalid objects.
- Predicting results before execution helps identify gaps in conceptual understanding.
- Reading method names and test requirements carefully helps avoid incorrect predictions.
- Recompiling before execution helps ensure that the latest source code is being tested.
- Exceptions do not automatically restore modified object state.

### Completion checklist

- [x] Original predictions recorded.
- [x] Revised predictions recorded separately.
- [x] Implementation plan posted on Issue #6.
- [x] Boundary tests implemented and executed.
- [x] Actual results recorded for all ten cases.
- [x] Prediction mismatches explained.
- [x] Final execution verified.
- [ ] Changes committed and pushed.
- [ ] Commit hash and evidence posted on Issue #6.
- [ ] Actual learning hours recorded.

## Day 5 — 11 December 2026

### M02 — Issue #7: Blueprint vs driver — Clean separation

- Branch: `feature/oop-fundamentals`
- Pull request: #1
- Issue: #7
- Actual learning hours: To be recorded
- Status: Code cleanup and regression testing completed; commit, push and review replies pending.

### Objective

Maintain a clean separation of responsibilities between the Book class and the Library driver class. Improve code readability, remove unnecessary code and comments, and address the existing pull request review comments without changing business behaviour.

### Changes made in Book.java

- Verified that all instance variables are private.
- Preserved the `final` modifier for immutable fields.
- Verified that no `System.out` statements exist inside the Book class.
- Preserved constructor validation and controlled borrowing and returning operations.
- Removed unnecessary and misleading comments.
- Added meaningful comments explaining the purpose of validation and object state protection.
- Improved spacing around method declarations, conditional statements and braces.
- Preserved all existing business logic and exception handling.

### Changes made in Library.java

- Verified that all Book objects are created through the constructor.
- Verified that object state is modified only through controlled methods.
- Removed 12 unused reference variable declarations from negative constructor tests.
- Preserved the constructor calls to ensure validation tests still execute.
- Retained the reference variable for the valid zero-copy Book object because its getters are used.
- Removed redundant test comments and unnecessary blank lines.
- Improved formatting of try-catch blocks and string concatenation.
- Changed `String args[]` to the conventional `String[] args` declaration.
- Added descriptive console output labels.
- Preserved all existing validation tests and the ten boundary tests from Issue #6.

### Regression testing

Successfully compiled and executed the application using:

`javac kata/Book.java kata/Library.java && java kata.Library`

| Test | Operation | Actual result | Available copies | Status |
|---|---|---|---|---|
| 1 | `borrowBook(7)` | Success | 0 | Passed |
| 2 | `borrowBook(1)` | IllegalStateException | 0 | Passed |
| 3 | `borrowBook(0)` | IllegalArgumentException | 0 | Passed |
| 4 | `borrowBook(-1)` | IllegalArgumentException | 0 | Passed |
| 5 | `returnBook(3)` | Success | 3 | Passed |
| 6 | `returnBook(4)` | Success | 7 | Passed |
| 7 | `returnBook(-2)` | IllegalArgumentException | 7 | Passed |
| 8 | Excess available copies | IllegalArgumentException | N/A | Passed |
| 9 | Negative total copies | IllegalArgumentException | N/A | Passed |
| 10 | Blank title | IllegalArgumentException | N/A | Passed |

### Regression testing summary

- Compilation: Successful
- Program execution: Successful
- Total boundary tests: 10
- Tests passed: 10
- Tests failed: 0
- Behaviour regressions detected: 0
- Existing business logic preserved.

### Concepts learned

#### 1. Separation of responsibilities

I learned that the Book class acts as a blueprint responsible for storing object information, validating arguments, protecting object state and implementing business rules.

The Library class acts as a driver responsible for creating objects, calling methods, handling exceptions and displaying results.

Keeping these responsibilities separate makes the Book class reusable in different applications without depending on console output.

#### 2. Exception propagation

Initially, I incorrectly believed that an exception caught inside the Book class would also reach the calling application.

I learned that when an exception is caught internally and is not rethrown, it does not propagate to the caller.

If the Book class throws an exception without catching it, the exception propagates to the calling application, where it can be handled appropriately.

I also learned that statements following an exception-throwing operation inside a try block are skipped when control transfers to the matching catch block.

#### 3. Meaningful and redundant comments

I learned that good comments explain why a particular operation or design decision is necessary rather than simply repeating what the code does.

For example:

Poor comment:

`// Checks return quantity`

Meaningful comment:

`// Prevents available copies from exceeding the total inventory.`

I also learned that unnecessary comments can be removed when the code is sufficiently understandable.

#### 4. Object creation without reference variables

I learned that Java allows constructor invocation without assigning the resulting object to a reference variable.

For example:

`Book book3 = new Book(...);`

This invokes the constructor and stores the object reference if construction succeeds.

`new Book(...);`

This invokes the constructor without storing the reference in a local variable.

The second approach is appropriate for our negative constructor tests because we only need to verify constructor validation and do not need to access the resulting object.

#### 5. Refactoring

I learned that refactoring improves the internal structure, readability and maintainability of code without changing its external behaviour.

Removing unused variables, improving comments and maintaining consistent formatting are examples of code cleanup.

#### 6. Regression testing

I learned that regression testing verifies whether previously working functionality continues to work after code modifications.

All ten boundary tests from Issue #6 were executed again after cleaning both Java classes, and their results matched the previous execution.

#### 7. Manual testing limitations

I identified that if a future developer accidentally removes the insufficient-copies validation, available copies could become negative without an exception being thrown.

The current manual driver does not always explicitly report a failed test when an expected exception is not thrown.

This helped me understand the importance of reliable failure detection and automated testing.

#### 8. Hardcoded values

I learned the difference between hardcoding object-specific information inside a blueprint class and supplying fixed sample data through a driver.

The Book class should receive object-specific information through constructor arguments. The driver may supply fixed sample values for demonstration and testing purposes.

### PR review comments

Reviewed all three existing comments on PR #1:

| Review comment | Implementation assessment |
|---|---|
| Missing access modifiers | Explicit access modifiers implemented |
| ACCESS MOD | Private fields and immutable fields implemented |
| Hardcoded values and main as driver | Constructor-based initialization and separation of responsibilities implemented |

Individual replies with relevant commit hashes are pending.

### Completion checklist

- [x] Implementation plan posted on Issue #7.
- [x] Understood blueprint and driver responsibilities.
- [x] Understood exception propagation.
- [x] Inspected Book.java.
- [x] Inspected Library.java.
- [x] Removed unused reference variables.
- [x] Improved comments and formatting.
- [x] Preserved existing business logic.
- [x] Completed regression testing.
- [x] All ten boundary tests passed.
- [x] Inspected existing PR review comments.
- [ ] Final Git verification completed.
- [ ] Changes committed and pushed.
- [ ] Individual PR review comments answered with commit hashes.
- [ ] Completion evidence posted on Issue #7.
- [ ] Actual learning hours recorded.
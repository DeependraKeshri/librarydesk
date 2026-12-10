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
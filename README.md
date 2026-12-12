# TrainConsistManagementApp

A Java console project demonstrating train consist and bogie management use cases, from collection operations through searching and validation.

## Features

- UC1: Initialize a train and display its consist summary.
- UC2: Add passenger bogies with `ArrayList` operations.
- UC3–UC5: Track unique, sorted, and insertion-ordered bogie IDs with set collections.
- UC6–UC7: Map bogies to capacity and sort them with a comparator.
- UC8–UC9: Filter passenger bogies with streams and group bogies by type.
- UC10–UC12: Count seats, validate train IDs and cargo codes, and check goods-bogie safety.
- UC13–UC15: Compare loop and stream performance, validate capacity with a custom exception, and handle safe cargo assignment.
- UC16–UC17: Sort passenger bogies by capacity and sort bogie names.
- UC18–UC20: Search bogie IDs linearly and with binary search, with invalid-search handling.

## How it was built

Developed use case by use case, each on its own feature branch (UC1 → UC20) merged through pull requests.

## Concepts used

Collections (`ArrayList`, `HashSet`, `TreeSet`, `LinkedHashSet`, `HashMap`), comparators, streams and collectors, sorting and searching, regular expressions, and exception handling appear in the use-case branches. The current main source demonstrates an array-based search guard and `IllegalStateException` when the train has no bogies.

## Run

From the repository root (JDK required):

```sh
mkdir -p /tmp/train-consist-classes
javac -d /tmp/train-consist-classes TrainConsistManagementAppStep/src/TrainConsistManagementApp.java
java -cp /tmp/train-consist-classes TrainConsistManagementApp
```

The current UC20 entry point intentionally uses an empty bogie array, so the last command demonstrates the expected `IllegalStateException` for searching an empty consist.

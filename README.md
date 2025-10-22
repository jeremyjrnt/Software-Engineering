# Software Engineering - Semester 3 Projects

This repository contains four Java programming projects developed as part of the Software Engineering course at Technion. Each project illustrates fundamental concepts of object-oriented programming and algorithms.

## Project 1: Sliding Puzzle Solver

### 🎯 Objective
Implement an A* search algorithm to automatically solve sliding puzzles of different sizes (2x1, 3x3, 4x4, etc.).

### 📋 Description
The sliding puzzle consists of a grid with numbered tiles and one empty space. The goal is to rearrange the tiles in ascending order by only moving tiles adjacent to the empty space.

### 🔧 Implementation
- **Algorithm**: A* search with Manhattan distance heuristic
- **Data Structures**: Priority Queue for frontier, HashSet for visited states
- **Main Classes**:
  - `Board`: Represents the game board state
  - `State`: Encapsulates a game state with comparison methods
  - `Node`: Search tree node with heuristic calculation
  - `Search`: Main A* search engine
  - `Action` and `Direction`: Handle possible movements

### 🎮 Features
- Support for variable-sized puzzles (format: "0 1|2 3" for 2x2)
- 60-second timeout per puzzle
- Statistics: number of expanded nodes, solution length
- Handling of unsolvable cases and memory errors

### 📊 Results
The program tests 14 different configurations and displays the number of successfully solved puzzles.

---

## Project 2: Mathematical Expression System and Clock Classes

### 🎯 Objective
Develop a complete system for:
1. **Part A**: `Clock` and `AccurateClock` class hierarchy with proper `equals()` and `toString()` management
2. **Part B**: Framework for evaluating complex mathematical expressions

### 📋 Description

#### Part A - Clock Classes
- `Clock`: Represents a basic clock (hours, minutes)
- `AccurateClock`: Extends Clock with seconds
- Proper implementation of `equals()`, `hashCode()`, and `toString()` methods

#### Part B - Mathematical Expressions
Expression evaluation system with support for:
- Integer and decimal literals (`IntegerLiteral`, `DoubleLiteral`)
- Binary operations: addition, subtraction, multiplication, division
- Multi-argument operations (`MultiAddition`, `MultiMultiplication`)
- Unary minus operator (`UnaryMinus`)
- Precision rounding (`RoundedExpression`)

### 🔧 Implementation
- **Composite Pattern**: All expressions inherit from abstract `Expression` class
- **Error Handling**: Custom `DivisionByZeroException` exception
- **Recursive Evaluation**: Each expression can evaluate its sub-expressions
- **Text Representation**: Automatic generation of literal form

### 🎮 Features
- Evaluation of complex arithmetic expressions
- Division by zero handling with error propagation
- Support for floating-point and integer numbers
- Configurable result rounding

---

## Project 3: Data Structures - Queue and ToDo List

### 🎯 Objective
Implement advanced data structures with:
1. **Part A**: Generic queue with iterator and deep cloning
2. **Part B**: Task management system with sorting and filtering

### 📋 Description

#### Part A - LinkedListQueue
Queue based on linked list with:
- Generic implementation (`Queue<T>`)
- Deep cloning support for elements
- Custom iterator
- Exception handling (`EmptyQueueException`)

#### Part B - ToDoList
Task management system with:
- Automatic sorting by due date
- Date-based filtering
- Duplicate prevention by description
- Deep cloning and equality comparison

### 🔧 Implementation
- **Main Classes**:
  - `LinkedListQueue`: Queue with doubly-linked nodes
  - `ToDoList`: Task list with dual chaining (insertion + sorting)
  - `Task`: Represents a task with description and date
  - `ToDoListIterator`: Iterator with date filtering

### 🎮 Features
- **Queue**: Enqueue, dequeue, peek, isEmpty, size, clone, iterate
- **ToDoList**: Automatically sorted addition, temporal filtering, cloning, equality
- **Error Handling**: `TaskAlreadyExistsException` for duplicates

### 📊 Tests
Comprehensive tests including deep cloning, copy independence, and reference management.

---

## Project 4: Binary Tree Algorithms and Synchronization

### 🎯 Objective
Develop binary tree algorithms and implement a thread-safe locking system:
1. **Part A**: Tree traversal algorithms and binary tree analysis
2. **Part B**: Reentrant lock with concurrency support

### 📋 Description

#### Part A - Tree Algorithms
- **PathFromRoot**: Path existence verification from root
- **LevelMostOccurrences**: Find level with most occurrences of a value

#### Part B - MyReentrantLock
Reentrant lock implementation with:
- Reentrancy support (same thread can acquire multiple times)
- `AutoCloseable` compatibility for try-with-resources
- Illegal release error handling

### 🔧 Implementation
- **Part A**:
  - `BinNode<T>`: Generic binary tree node
  - Recursive breadth-first and depth-first traversal algorithms
  
- **Part B**:
  - `MyReentrantLock`: Uses `AtomicBoolean` for synchronization
  - Lock counter for reentrancy
  - Owner thread identification

### 🎮 Features
- **Tree Traversal**: Character-by-character path search
- **Statistical Analysis**: Occurrence counting by level
- **Concurrency**: Thread-safe locking with reentrancy
- **Error Handling**: `IllegalReleaseAttempt` for illegal releases

### 📊 Tests
Concurrency tests with 100 iterations and 200,000 increments per thread to verify shared data integrity.

---

## 🛠️ Technologies and Concepts Used

### Languages and Tools
- **Java**: Main language with Java 8+ features
- **Algorithms**: A*, tree traversal, data structures
- **Concurrency**: AtomicBoolean, Thread synchronization

### Design Patterns
- **Composite Pattern**: Mathematical expression system
- **Iterator Pattern**: Custom collection traversal
- **Cloneable Pattern**: Deep cloning of complex objects

### Software Engineering Concepts
- **Encapsulation**: Well-defined interfaces
- **Inheritance**: Logical class hierarchies
- **Polymorphism**: Virtual methods and overloading
- **Exception Handling**: Custom exceptions
- **Generics**: Type safety and reusability
- **Thread Safety**: Synchronization and atomicity

## 📚 File Structure

```
Software-Engineering/
├── Project1/          # Puzzle solver
├── Project2/          # Expressions and Clock
├── Project3/          # Queue and ToDoList  
├── Project4/          # Trees and Lock
└── README.md          # This documentation
```

Each project contains its Java classes, generated JavaDoc documentation, and test output files.

## 🎓 Educational Objectives Achieved

- Mastery of fundamental data structures
- Implementation of complex search algorithms
- Advanced object-oriented programming
- Concurrency management and synchronization
- Java development best practices
- Comprehensive documentation and testing
## 🧱 Design Pattern For BrainXNext

Design patterns are divided into **three main categories** as per the *Gang of Four (GoF)* classification, plus **modern extensions** for concurrency and architecture.

---

## 🎯 1. Creational Design Patterns
> Focus on **object creation** mechanisms — making systems independent of how objects are created or combined.

| Pattern | Description | Example Use |
|----------|--------------|--------------|
| **Singleton** | Ensures only one instance of a class exists globally. | Database connection, Logger |
| **Factory Method** | Defines an interface for object creation, letting subclasses decide the type. | UI components factory |
| **Abstract Factory** | Creates families of related objects without specifying their classes. | GUI toolkit for OS-specific buttons |
| **Builder** | Builds complex objects step-by-step. | Building a computer or report generator |
| **Prototype** | Clones existing objects to create new ones. | Game character duplication |
| **Object Pool** *(extra)* | Manages a set of reusable objects. | Thread or connection pools |
| **Dependency Injection** *(modern)* | Injects dependencies instead of creating them internally. | Spring, Angular DI systems |

---

## 🧩 2. Structural Design Patterns
> Deal with **object composition** — how classes and objects are combined to form larger structures.

| Pattern | Description | Example Use |
|----------|--------------|--------------|
| **Adapter** | Converts one interface into another expected by the client. | Legacy API integration |
| **Bridge** | Decouples abstraction from implementation. | Remote control and devices |
| **Composite** | Treats individual and composite objects uniformly. | Folder-file hierarchy |
| **Decorator** | Dynamically adds behavior to objects. | GUI components (scrollbars, borders) |
| **Facade** | Simplifies complex subsystems behind a unified interface. | `JDBC`, REST APIs |
| **Flyweight** | Minimizes memory by sharing data among similar objects. | Game objects (trees, bullets) |
| **Proxy** | Controls access to another object. | Virtual proxy, lazy loading, caching |
| **Private Class Data** *(extra)* | Restricts access to internal fields. | Immutable configurations |

---

## ⚙️ 3. Behavioral Design Patterns
> Concerned with **communication** and **responsibility assignment** between objects.

| Pattern | Description | Example Use |
|----------|--------------|--------------|
| **Observer** | Defines a one-to-many dependency; when one object changes, others are notified. | Event listeners, GUIs |
| **Strategy** | Defines interchangeable algorithms or behaviors. | Payment methods, sorting algorithms |
| **Command** | Encapsulates requests as objects. | Undo/redo systems |
| **Chain of Responsibility** | Passes requests through a chain until one handles it. | Support ticket systems |
| **State** | Alters object behavior when internal state changes. | Traffic light controller |
| **Mediator** | Centralizes communication between components. | Chatroom system |
| **Memento** | Captures and restores object state. | Game checkpoints |
| **Template Method** | Defines an algorithm structure; subclasses redefine certain steps. | Data parsing, AI routines |
| **Iterator** | Provides a way to access elements sequentially. | Collections in Java/Python |
| **Visitor** | Adds operations to existing structures without modifying them. | Compilers, document traversal |
| **Interpreter** | Defines a grammar and interprets sentences. | Expression evaluator, SQL engine |
| **Null Object** *(extra)* | Provides a default no-op implementation instead of null. | Default logger |

---

## 🔁 4. Concurrency Design Patterns *(Modern)*

| Pattern | Description | Example Use |
|----------|--------------|--------------|
| **Thread Pool** | Manages a pool of reusable threads. | Java ExecutorService |
| **Producer–Consumer** | Separates production and consumption of tasks. | Queues, pipelines |
| **Future / Promise** | Represents an async computation result. | Async API calls |
| **Reactor** | Handles asynchronous I/O. | Node.js event loop |
| **Active Object** | Decouples method execution from invocation. | Background processing |

---

## 🧬 5. SOLID Principles (Applied with Design Patterns)
> These principles ensure **clean, maintainable, and scalable** design.

| Principle | Description | Related Patterns |
|------------|--------------|------------------|
| **S – Single Responsibility** | A class should have one reason to change. | Strategy, State |
| **O – Open/Closed** | Open for extension, closed for modification. | Decorator, Factory |
| **L – Liskov Substitution** | Subclasses should be replaceable by base class. | Bridge, Template Method |
| **I – Interface Segregation** | Many specific interfaces are better than one large one. | Adapter, Facade |
| **D – Dependency Inversion** | Depend on abstractions, not concretions. | Abstract Factory, Dependency Injection |

---

## 🧠 Refactoring & Code Smells
> Detecting and improving bad design before it becomes technical debt.

| Code Smell | Description | Refactoring Technique |
|-------------|--------------|------------------------|
| **Long Method** | Method does too much. | Extract Method |
| **Large Class** | Class has too many responsibilities. | Extract Class |
| **Feature Envy** | One class heavily uses another’s data. | Move Method |
| **Data Clumps** | Same group of data appears together. | Introduce Parameter Object |
| **Shotgun Surgery** | Small change affects many places. | Move Method / Class |
| **Temporary Field** | Instance variables used occasionally. | Introduce Null Object |
| **Inappropriate Intimacy** | Classes too dependent on each other. | Hide Delegate |

---


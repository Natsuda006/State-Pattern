# Gumball Machine - State Pattern Example

This project is a simple implementation of the **State Design Pattern** in Java. It simulates a gumball machine that changes its behavior based on its current state.

## About the State Pattern

The State pattern is a behavioral design pattern that allows an object to alter its behavior when its internal state changes. The object appears to change its class. This pattern is used to encapsulate the state-specific behavior in separate classes and delegate the work to the object representing the current state.

In this example, the `GumballMachine` can be in one of the following states:
- `NoQuarterState`: The machine is waiting for a quarter.
- `HasQuarterState`: The machine has a quarter and is waiting for the crank to be turned.
- `SoldState`: The machine is dispensing a gumball.
- `SoldOutState`: The machine is out of gumballs.

Each state is represented by a class that implements the `State` interface. The `GumballMachine` class holds a reference to the current state object and delegates all state-specific actions to it.

## Class Diagram

```mermaid
classDiagram
    State <|.. NoQuarterState
    State <|.. HasQuarterState
    State <|.. SoldState
    State <|.. SoldOutState

    GumballMachine o-- State
    GumballMachine o-- NoQuarterState
    GumballMachine o-- HasQuarterState
    GumballMachine o-- SoldState
    GumballMachine o-- SoldOutState

    NoQuarterState ..> GumballMachine : uses
    HasQuarterState ..> GumballMachine : uses
    SoldState ..> GumballMachine : uses
    SoldOutState ..> GumballMachine : uses

    class State {
        <<interface>>
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +dispense()
    }

    class GumballMachine {
        -soldOutState: State
        -noQuarterState: State
        -hasQuarterState: State
        -soldState: State
        -state: State
        -count: int
        +GumballMachine(int)
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +setState(State)
        +releaseBall()
        +getHasQuarterState(): State
        +getNoQuarterState(): State
        +getSoldOutState(): State
        +getSoldState(): State
        +getCount(): int
    }

    class NoQuarterState {
        -gumballMachine: GumballMachine
        +NoQuarterState(GumballMachine)
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +dispense()
    }

    class HasQuarterState {
        -gumballMachine: GumballMachine
        +HasQuarterState(GumballMachine)
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +dispense()
    }

    class SoldState {
        -gumballMachine: GumballMachine
        +SoldState(GumballMachine)
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +dispense()
    }

    class SoldOutState {
        -gumballMachine: GumballMachine
        +SoldOutState(GumballMachine)
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +dispense()
    }
```

## How to Run

1.  **Compile the Java files:**
    ```bash
    javac src/*.java -d bin
    ```

2.  **Run the test driver:**
    ```bash
    java -cp bin GumballMachineTest
    ```

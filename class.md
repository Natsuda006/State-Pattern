# Class Diagram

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
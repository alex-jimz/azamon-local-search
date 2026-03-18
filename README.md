# Azamon Local Search

This project applies local search techniques to a travel-offer assignment optimization problem.

## Developers
- [Federica Caretta](https://www.linkedin.com/in/fcarettacortegiani/)
- [Alex Jimenez Sanso](https://www.linkedin.com/in/alex-jimenez-sanso/)
- [Carlos Lesmes](https://www.linkedin.com/in/carlos-lesmes-b17130251/)

## Project description

Many real-world optimization problems require assigning resources under constraints, where searching every possible configuration is not feasible because the space grows exponentially. This project models that scenario with travel clients and offers:

- Each client has preferences and constraints for the travel offers they can receive.
- Each offer has characteristics such as price and capacity.
- The objective is to assign offers to clients to maximize overall client satisfaction while minimizing total cost.

The problem is solved as a local search optimization task. Instead of exhaustive exploration, the system iteratively improves a current assignment by applying small changes and moving toward better solutions.

### State representation and operators

Each state is a complete assignment of offers to clients. Candidate neighboring states are generated with operators that modify the current solution:

- Move: assign a client to a different offer
- Swap: exchange the offers assigned to two clients
- Swap 2x1: redistribute assignments among multiple clients
- Empty and Fill: remove assignments from a specific offer and redistribute them

These operators allow the search process to explore the solution space and progressively improve solution quality.

### Heuristics

The quality of a state is evaluated with different heuristics:

- Cost heuristic: evaluates the economic cost of the current assignment.
- Happiness heuristic: evaluates how well client preferences are satisfied.
- Combined heuristic: balances cost and happiness through weighted factors.

### Initial solution strategies

Different strategies are available to generate initial assignments. The starting solution can strongly influence performance, convergence speed, and final quality.

Once initialized, the local search loop repeatedly applies operators according to the selected heuristic to reach a high-quality solution that balances low cost and high satisfaction.

### Experimental evaluation

The project includes experiments to compare:

- heuristics,
- neighborhood operators,
- and initial solution strategies.

The experiments measure both solution quality and computational performance.

This project was developed as part of the Artificial Intelligence course at FIB-UPC (Universitat Politècnica de Catalunya).

## Build and run instructions

### Compile

From the terminal, run:

```bash
javac -d "out/production/IA - Practica 1" -classpath lib/Azamon.jar:lib/AIMA.jar src/Azamon/*.java
```

### Run

1. In `Azamon.java`, choose the experiment to execute in the `main` function.
2. Run from the terminal:

```bash
java -classpath "out/production/IA - Practica 1:lib/Azamon.jar:lib/AIMA.jar" Azamon.Azamon
```

### Generate graphs

1. In `graph.py`, select the experiment to plot.
2. From the repository root, run:

```bash
python graph.py
```

Note: experiment 5 results are plotted and obtained together with experiment 4.

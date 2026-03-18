# Azamon Local Search

Azamon is a logistics optimization problem for package distribution. Each day, the company must assign outgoing packages to shipping offers from multiple carriers while satisfying capacity, delivery-time, and customer-satisfaction constraints.

## Developers
- [Federica Caretta](https://www.linkedin.com/in/fcarettacortegiani/)
- [Alex Jimenez Sanso](https://www.linkedin.com/in/alex-jimenez-sanso/)
- [Carlos Lesmes](https://www.linkedin.com/in/carlos-lesmes-b17130251/)


## Problem description

For a given day and city, we must choose a distribution of packages among available offers so as to minimize cost and/or maximize customer happiness.

Each carrier offer is characterized by:
- Maximum total package weight it can transport (between 5 and 50 kg, in 5 kg increments)
- Price per transported kilogram
- Number of days to deliver

Each package has:
- Weight in multiples of 0.5 kg (never above 10 kg)
- Priority-dependent delivery requirement and extra cost:
  - Priority 1 day: must be delivered in 1 day, +€5
  - Priority 2–3 days: must be delivered in at most 3 days, +€3
  - Priority 4–5 days: must be delivered in at most 5 days, +€1.5

Additional logistics cost:
- Storage in warehouse before pickup, at €0.25 per kilogram per day
- Happiness contribution based on how early each package is delivered

The search space grows very quickly with number of packages and offers, and finding the exact optimum under all constraints is hard. A full exhaustive search is usually impractical.

This motivates a local-search approach: we can compute the cost of any distribution directly, which makes objective evaluation fast, and we accept high-quality (possibly suboptimal) solutions.

## Search model

A candidate state is one complete assignment of packages to offers.

Neighborhood operators used to explore adjacent solutions include:
- Move: assign a package to a different offer
- Swap: exchange assignments between two packages
- Swap 2x1: redistribute multiple assignments
- Empty and Fill: empty one offer and reallocate its packages

These moves allow incremental exploration of the assignment space.

## Heuristics

The project uses different objective functions to guide search:
- Cost heuristic
- Happiness heuristic
- Combined weighted heuristic (cost + happiness trade-off)

## Search strategies

The code implements and compares local search strategies, including:
- Hill Climbing
- Simulated Annealing

Different initialization methods are used because starting states strongly affect search quality and convergence.

The experiments evaluate algorithm behavior over solution quality and execution cost.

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

package Azamon;

import aima.search.framework.HeuristicFunction;

public class AzamonHeuristicFunctionCostAndHappiness implements HeuristicFunction {

    private double happinessWeight;
    private double costWeight;
    private double happinessMagnitude;
    private double costMagnitude;

    // Constructor que acepta los pesos para felicidad y coste
    public AzamonHeuristicFunctionCostAndHappiness(double happinessWeight, double costWeight, double happinessMagnitude, double costMagnitude) {
        this.happinessWeight = happinessWeight;
        this.costWeight = costWeight;
        this.costMagnitude = costMagnitude;
        this.happinessMagnitude = happinessMagnitude;
    }

    public AzamonHeuristicFunctionCostAndHappiness() {
        this.happinessWeight = 0.1;
        this.costWeight = 0.9;
        this.costMagnitude = 1200;
        this.happinessMagnitude = 50;
    }

    @Override
    public double getHeuristicValue(Object stateObj) {
        AzamonState state = (AzamonState) stateObj;
        int happiness = state.getHappiness();
        double cost = state.getCost();

        return -happinessWeight * happiness / happinessMagnitude + costWeight * cost / costMagnitude;
    }
}
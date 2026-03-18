package Azamon;

import aima.search.framework.HeuristicFunction;

public class AzamonHeuristicFunctionCost implements HeuristicFunction {
    @Override
    public double getHeuristicValue(Object stateObj) {
        AzamonState state = (AzamonState) stateObj;
        return state.getCost();
    }
}

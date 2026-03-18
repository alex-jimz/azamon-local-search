package Azamon;

import aima.search.framework.HeuristicFunction;

public class AzamonHeuristicFunctionHappiness implements HeuristicFunction {
    @Override
    public double getHeuristicValue(Object stateObj) {
        AzamonState state = (AzamonState) stateObj;
        return -1*state.getHappiness();
    }
}

package Azamon;

import aima.search.framework.GoalTest;
import aima.search.framework.Successor;


import java.util.List;

public class AzamonGoalTest implements GoalTest {
    // both Hill Climbing and Simulated Annealing do not use this function, 
    // so we implemented it to always return false
    @Override
    public boolean isGoalState(Object state) {
        return false;
    }
}
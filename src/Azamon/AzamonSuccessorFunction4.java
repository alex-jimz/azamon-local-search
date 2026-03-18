package Azamon;

import aima.search.framework.SuccessorFunction;
import aima.search.framework.Successor;

import java.util.ArrayList;
import java.util.List;

public class AzamonSuccessorFunction4 implements SuccessorFunction {
    @Override
    public List getSuccessors(Object stateObj) {
        AzamonState state = (AzamonState) stateObj;
        ArrayList list = new ArrayList();
        int packageSize = state.getPackageInOfferSize();
        int offerSize = state.getFreeSpaceSize();
        String message;
        for (int i = 0; i < offerSize; ++i) {
            for (int j = 0; j < offerSize; ++j) {
                message = "Emptied offer " + i + " and filled offer " + j;
                list.add(new Successor(message, state.emptyAndFillSpecificOffer(i, j)));
            }
        }

        for (int i = 0; i < packageSize; ++i) {
            for (int j = 0; j < offerSize; ++j) {
                message = "Moved package " + i + " to offer " + j;
                if (state.canMove(i,j)) list.add(new Successor(message,state.move(i,j)));
            }
        }

        return list;
    }
}

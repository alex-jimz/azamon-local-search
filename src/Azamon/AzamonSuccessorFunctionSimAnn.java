package Azamon;

import aima.search.framework.Search;
import aima.search.framework.Successor;
import aima.search.framework.SuccessorFunction;
import aima.search.informed.SimulatedAnnealingSearch;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AzamonSuccessorFunctionSimAnn implements SuccessorFunction {

    @Override
    public List<Successor> getSuccessors(Object stateObj) {
        AzamonState state = (AzamonState) stateObj;
        ArrayList<Successor> list = new ArrayList<>();
        int packageSize = state.getPackageInOfferSize();
        int offerSize = state.getFreeSpaceSize();

        String message;

        Random random = new Random();
        int totalEmptyFillSuccessors = offerSize * (offerSize-1);
        int totalMoveSuccessors = packageSize * offerSize;
        int totalSuccessors = totalEmptyFillSuccessors + totalMoveSuccessors;

        boolean nextSuccFound = false;

        while (!nextSuccFound) {
            int succ = random.nextInt(totalSuccessors);
            if (succ < totalMoveSuccessors) {
                int p = random.nextInt(packageSize);
                int o = random.nextInt(offerSize);
                if (state.canMove(p,o)) {
                    AzamonState successor = state.move(p,o);
                    message = "Moved package " + p + " to offer " + o;
                    list.add(new Successor(message, successor));
                    nextSuccFound = true;
                }
            }
            else  {

                int o1 = random.nextInt(offerSize);
                int o2 = random.nextInt(offerSize);

                while (o1 == o2) o2 = random.nextInt(offerSize);

                message = "Emptied offer " + o1 + " and filled offer " + o2;
                list.add(new Successor(message, state.emptyAndFillSpecificOffer(o1, o2)));
                nextSuccFound = true;

            }
        }

        return list;
    }

}

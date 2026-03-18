package Azamon;

import aima.search.framework.SuccessorFunction;
import aima.search.framework.Successor;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class AzamonSuccessorFunction implements SuccessorFunction {

    private static final String CSV_FILE = "happiness_cost.csv";

    @Override
    public List getSuccessors(Object stateObj) {
        //2 for anidados paquete x paquete
            //si se puede canSwap, swap
        AzamonState state = (AzamonState) stateObj;
        ArrayList list = new ArrayList();
        int packageSize = state.getPackageInOfferSize();
        int offerSize = state.getFreeSpaceSize();
        String message;
        for (int i = 0; i < packageSize; ++i) {
            for (int j = i+1; j < packageSize; ++j) {
                message = "Swapped package " + i + " and " + j;
                if (state.canSwap(i,j)) list.add(new Successor(message,state.swap(i,j)));
            }
        }

        //2 for anidados paquete x oferta
            //si se puede canMove, move
        for (int i = 0; i < packageSize; ++i) {
            for (int j = 0; j < offerSize; ++j) {
                message = "Moved package " + i + " to offer " + j;
                if (state.canMove(i,j)) {
                    list.add(new Successor(message, state.move(i, j)));
                }
            }
        }

        return list;
    }

}

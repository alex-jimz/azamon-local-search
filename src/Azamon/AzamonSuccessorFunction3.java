package Azamon;

import aima.search.framework.Successor;
import aima.search.framework.SuccessorFunction;

import java.util.ArrayList;
import java.util.List;

public class AzamonSuccessorFunction3 implements SuccessorFunction {
    @Override
    public List getSuccessors(Object stateObj) {
        //2 for anidados paquete x paquete
        //si se puede canSwap2x1, swap2x1
        AzamonState state = (AzamonState) stateObj;
        ArrayList list = new ArrayList();
        int packageSize = state.getPackageInOfferSize();
        int offerSize = state.getFreeSpaceSize();
        String message;
        for (int i = 0; i < packageSize; ++i) {
            for (int j = i+1; j < packageSize; ++j) {

                int offer_i = state.getPackageInOffer()[i];
                int offer_j = state.getPackageInOffer()[j];
                if (offer_i == offer_j) {
                    for (int k = 0; k < packageSize; ++k) {
                        if(k != j && k != i && state.getPackageInOffer()[k] != offer_i){
                            message = "Swapped packages " + i + " and " + j + " with package " + k;
                            if (state.canSwap2x1(i,j,k)){
                                list.add(new Successor(message,state.swap2x1(i,j,k)));
                            } 
                        }
                    }
                }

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

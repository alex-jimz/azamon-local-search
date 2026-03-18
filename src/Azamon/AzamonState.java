package Azamon;

import IA.Azamon.Oferta;
import IA.Azamon.Paquete;
import IA.Azamon.Paquetes;
import IA.Azamon.Transporte;

import java.util.ArrayList;
import java.util.Comparator;

public class AzamonState {

    static Paquetes packages;
    static Transporte transport;
    static float storageCost;

    int[] packageInOffer;
    double[] freeSpace;
    double cost;
    int happiness;

    public AzamonState(int creadora) {
        packageInOffer = new int[packages.size()];
        freeSpace = new double[transport.size()];
        cost = 0; happiness = 0;

        // Criterio simple: sin tener en cuenta coste
        // Ordenar paquetes por prioridad (1: más urgente, 3: menos urgente)
        packages.sort(Comparator.comparingInt(Paquete::getPrioridad));
        try {
            if (creadora == 0) {
                method0();
            } else if (creadora == 1) {
                method1();
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Error during initialization: " + e.getMessage());
            throw e;
        }
    }

    private void method0(){
        // Ordenar ofertas por días de entrega (menor a mayor)
        transport.sort(Comparator.comparingInt(Oferta::getDias));

        // Inicializar el espacio libre de cada oferta
        for (int i = 0; i < transport.size(); i++) {
            freeSpace[i] = transport.get(i).getPesomax();  // Al principio, cada oferta tiene su capacidad total disponible
        }

        // Asignar paquetes a las ofertas
        for (int i = 0; i < packages.size(); i++) {
            double pesoPaquete = packages.get(i).getPeso();
            for (int j = 0; j < transport.size(); j++) {
                // Verificar si la oferta tiene suficiente espacio para el paquete
                if (freeSpace[j] >= pesoPaquete) {
                    // Asignar el paquete a la oferta j
                    packageInOffer[i] = j;  // Indica que el paquete i se asignó a la oferta j
                    freeSpace[j] -= pesoPaquete;  // Reducir el espacio disponible de la oferta

                    cost += storageCost(i, j) + pesoPaquete * transport.get(j).getPrecio();
                    happiness += calculateHappiness(i, j);

                    break;  // Pasar al siguiente paquete
                }
            }
        }

        //Controlamos que es solución
        int n = packages.size();
        int m = transport.size();
        //1. Todos los paquetes estan en una oferta
        for (int i = 0; i < n; ++i) {
            int o = packageInOffer[i];
            if (o < 0 || o >= m) throw new IllegalArgumentException("Package " + i + " in non existent offer.");;
        }

        for (int i = 0; i < m; ++i) {
            double f = freeSpace[i];
            if (f < 0) throw new IllegalArgumentException("Offer " + i + " is too full. Free space cannot be negative.");
        }
    }

    private void method1(){
        // Ordenar ofertas por precios (menor a mayor)
        transport.sort(Comparator.comparingDouble(Oferta::getPrecio));

        // Inicializar el espacio libre de cada oferta
        for (int i = 0; i < transport.size(); i++) {
            freeSpace[i] = transport.get(i).getPesomax();  // Al principio, cada oferta tiene su capacidad total disponible
        }

        // Asignar paquetes a las ofertas
        for (int i = 0; i < packages.size(); i++) {
            double pesoPaquete = packages.get(i).getPeso();
            for (int j = 0; j < transport.size(); j++) {
                // Verificar si la oferta tiene suficiente espacio para el paquete
                if (freeSpace[j] >= pesoPaquete && transport.get(j).getDias() <= maxDays(packages.get(i).getPrioridad())) {
                    // Asignar el paquete a la oferta j
                    packageInOffer[i] = j;  // Indica que el paquete i se asignó a la oferta j
                    freeSpace[j] -= pesoPaquete;  // Reducir el espacio disponible de la oferta

                    cost += storageCost(i, j) + pesoPaquete * transport.get(j).getPrecio();
                    happiness += calculateHappiness(i, j);

                    break;  // Pasar al siguiente paquete
                }
            }
        }

        //Controlamos que es solución
        int n = packages.size();
        int m = transport.size();
        //1. Todos los paquetes estan en una oferta
        for (int i = 0; i < n; ++i) {
            int o = packageInOffer[i];
            if (o < 0 || o >= m) throw new IllegalArgumentException("Package " + i + " in non existent offer.");;
        }

        for (int i = 0; i < m; ++i) {
            double f = freeSpace[i];
            if (f < 0) throw new IllegalArgumentException("Offer " + i + " is too full. Free space cannot be negative.");
        }
    }

    private int maxDays(int priority) {
        return switch (priority) {
            case 0 -> 1;
            case 1 -> 3;
            case 2 -> 5;
            default -> -1;
        };
    }

    private int calculateHappiness(int p, int o) {
        // Determinar el número mínimo de días permitidos por la prioridad del paquete
        int diasMinimosSegunPrioridad = switch (packages.get(p).getPrioridad()) {
            case 0 -> 1;  // Prioridad 1: Debe llegar en 1 día
            case 1 -> 2;  // Prioridad 2: Debe llegar en 2-3 días
            case 2 -> 4;  // Prioridad 3: Debe llegar en 4-5 días
            default -> 0;
        };

        // La felicidad es la diferencia entre los días máximos permitidos y los días de la oferta
        int diasDeAdelanto = diasMinimosSegunPrioridad - transport.get(o).getDias();

        // Si llega antes de lo que esperaba el cliente, genera felicidad
        return Math.max(diasDeAdelanto, 0);  // Solo consideramos días positivos, no puede haber felicidad negativa
    }

    public AzamonState(AzamonState s) {
        this.packageInOffer = new int[s.packageInOffer.length];
        System.arraycopy(s.packageInOffer, 0, this.packageInOffer, 0, s.packageInOffer.length);
        this.freeSpace = new double[s.freeSpace.length];
        System.arraycopy(s.freeSpace, 0, this.freeSpace, 0, s.freeSpace.length);
        this.cost = s.cost;
        this.happiness = s.happiness;
    }

    public int[] getPackageInOffer() {
        return packageInOffer;
    }

    public void setPackageInOffer(int[] packageInOffer) {
        this.packageInOffer = packageInOffer;
    }

    public int getPackageInOfferSize() { return packageInOffer.length; }

    public double[] getFreeSpace() {
        return freeSpace;
    }

    public void setFreeSpace(double[] freeSpace) {
        this.freeSpace = freeSpace;
    }

    public int getFreeSpaceSize() { return freeSpace.length; }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getHappiness() {
        return happiness;
    }

    public void setHappiness(int happiness) {
        this.happiness = happiness;
    }

    public double storageCost(int p, int o) {
        double weight = packages.get(p).getPeso();
        int days = transport.get(o).getDias();
        if (days == 3 || days == 4) return weight*storageCost;
        else if (days == 5 ) return 2*weight*storageCost;
        else return 0;
    }

    private boolean checkPriorityCompatibilty(int daysO, int priorityP) {
        if (priorityP == 0 && daysO > 1) return false;
        if (priorityP == 1 && daysO > 3) return false;
        return true;
    }

    public boolean canSwap(int p1, int p2) {
        double pesoP1 = packages.get(p1).getPeso();
        double pesoP2 = packages.get(p2).getPeso();
        double freeSpaceO1 = freeSpace[packageInOffer[p1]] + pesoP1 - pesoP2;
        double freeSpaceO2 = freeSpace[packageInOffer[p2]] + pesoP2 - pesoP1;
        if (freeSpaceO1 < 0 || freeSpaceO2 < 0) return false;

        int daysP1 = transport.get(packageInOffer[p1]).getDias();
        int daysP2 = transport.get(packageInOffer[p2]).getDias();
        int priorityP1 = packages.get(p1).getPrioridad();
        int priorityP2 = packages.get(p2).getPrioridad();
        if (!checkPriorityCompatibilty(daysP2, priorityP1)) return false;
        if (!checkPriorityCompatibilty(daysP1, priorityP2)) return false;

        return true;
    }

    public boolean canMove(int p, int o) {

        double peso = packages.get(p).getPeso();
        double freeSpaceO = freeSpace[o] - peso;
        if (freeSpaceO < 0) return false;

        int priority = packages.get(p).getPrioridad();
        int days = transport.get(o).getDias();

        if (!checkPriorityCompatibilty(days, priority)) return false;

        return true;
    }

    //p1 and p2 are in the same offer
    public boolean canSwap2x1(int p1, int p2, int p3) {

        double pesoP1 = packages.get(p1).getPeso();
        double pesoP2 = packages.get(p2).getPeso();
        double pesoP3 = packages.get(p3).getPeso();

        double freeSpaceO1 = freeSpace[packageInOffer[p1]] + pesoP1 + pesoP2 - pesoP3; // offer 1 after receiving p3
        double freeSpaceO2 = freeSpace[packageInOffer[p3]] + pesoP3 - pesoP1 - pesoP2; // offer 2 after receiving p1 and p2

        if (freeSpaceO1 < 0 || freeSpaceO2 < 0) return false;

        int daysP1 = transport.get(packageInOffer[p1]).getDias(); // days for offer 1
        int daysP3 = transport.get(packageInOffer[p3]).getDias(); // days for offer 2

        int priorityP1 = packages.get(p1).getPrioridad();
        int priorityP2 = packages.get(p2).getPrioridad();
        int priorityP3 = packages.get(p3).getPrioridad();

        if (!checkPriorityCompatibilty(daysP3, priorityP1) || !checkPriorityCompatibilty(daysP3, priorityP2)) {
            return false;
        }

        if (!checkPriorityCompatibilty(daysP1, priorityP3)) {
            return false;
        }

        return true;
    }

    public AzamonState swap(int p1, int p2) {
        AzamonState s = new AzamonState(this);

        double pesoP1 = packages.get(p1).getPeso();
        double pesoP2 = packages.get(p2).getPeso();
        double precioOfertaOldP1 = transport.get(packageInOffer[p1]).getPrecio();
        double precioOfertaOldP2 = transport.get(packageInOffer[p2]).getPrecio();
        double costOrigP1 = pesoP1*precioOfertaOldP1 + storageCost(p1, packageInOffer[p1]);
        double costOrigP2 = pesoP2*precioOfertaOldP2 + storageCost(p2, packageInOffer[p2]);
        double costNewP1 = pesoP1*precioOfertaOldP2 + storageCost(p1, packageInOffer[p2]);
        double costNewP2 = pesoP2*precioOfertaOldP1 + storageCost(p2, packageInOffer[p1]);

        s.cost += - (costOrigP1 + costOrigP2) + (costNewP1 + costNewP2);
        s.happiness += calculateHappiness(p1,packageInOffer[p2]) + calculateHappiness(p2, packageInOffer[p1]) - calculateHappiness(p1, packageInOffer[p1]) - calculateHappiness(p2, packageInOffer[p2]);
        s.happiness = Math.max(0, s.happiness);

        s.freeSpace[packageInOffer[p1]] += pesoP1 - pesoP2;
        s.freeSpace[packageInOffer[p2]] += pesoP2 - pesoP1;

        int aux_p1 = packageInOffer[p2];
        s.packageInOffer[p2] = packageInOffer[p1];
        s.packageInOffer[p1] = aux_p1;

        return s;
    }

    public AzamonState move(int p, int o) {
        AzamonState s = new AzamonState(this);

        double peso = packages.get(p).getPeso();
        double priceOldOffer = transport.get(s.packageInOffer[p]).getPrecio();
        double priceNewOffer = transport.get(o).getPrecio();
        double costOrig = peso*priceOldOffer + storageCost(p, s.packageInOffer[p]);
        double costNew = peso*priceNewOffer + storageCost(p, o);

        s.cost += costNew - costOrig;
        s.happiness += calculateHappiness(p,o) - calculateHappiness(p, packageInOffer[p]);
        s.happiness = Math.max(0, s.happiness);

        s.freeSpace[packageInOffer[p]] += peso;
        s.freeSpace[o] -= peso;

        s.packageInOffer[p] = o;

        return s;
    }

    public AzamonState swap2x1(int o1p1, int o1p2, int o2p) {
        AzamonState s = new AzamonState(this);

        double pesoO1P1 = packages.get(o1p1).getPeso();
        double pesoO1P2 = packages.get(o1p2).getPeso();
        double pesoO2P = packages.get(o2p).getPeso();

        int o1 = packageInOffer[o1p1];
        int o2 = packageInOffer[o2p];

        double priceO1 = transport.get(o1).getPrecio();
        double priceO2 = transport.get(o2).getPrecio();

        double oldCostO1 = pesoO1P1*priceO1 + pesoO1P2*priceO1 + storageCost(o1p1, o1) + storageCost(o1p2, o1);
        double oldCostO2 = pesoO2P*priceO2 + storageCost(o2p, o2);
        double newCostO1 = pesoO2P*priceO1 + storageCost(o2p, o1);
        double newCostO2 = pesoO1P1*priceO2 + pesoO1P2*priceO2 + storageCost(o1p1, o2) + storageCost(o1p2, o2);

        s.cost += (newCostO1 - oldCostO1) + (newCostO2 - oldCostO2);
        s.happiness += calculateHappiness(o1p1, o2) + calculateHappiness(o1p2, o2) + calculateHappiness(o2p, o1) - (calculateHappiness(o1p1, o1) + calculateHappiness(o1p2, o1) + calculateHappiness(o2p, o2));
        s.happiness = Math.max(0, s.happiness);

        s.freeSpace[o1] += pesoO1P1 + pesoO1P2 - pesoO2P;
        s.freeSpace[o2] += pesoO2P - pesoO1P1 - pesoO1P2;

        s.packageInOffer[o1p1] = o2;
        s.packageInOffer[o1p2] = o2;
        s.packageInOffer[o2p] = o1;

        return s;
    }

    public AzamonState emptyAndFillSpecificOffer(int emptyOfferIndex, int fillOfferIndex) {
        AzamonState s = new AzamonState(this);
        int[] packages = s.getPackageInOffer();
        for(int i = 0; i < packages.length; ++i){
            if(packages[i] == emptyOfferIndex && s.canMove(i, fillOfferIndex)){
                s = s.move(i, fillOfferIndex);
            }
        }
        return s;
    }

}

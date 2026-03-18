package Azamon;

import IA.Azamon.Paquetes;
import IA.Azamon.Transporte;
import aima.search.framework.Problem;
import aima.search.framework.Search;
import aima.search.framework.SearchAgent;
import aima.search.informed.HillClimbingSearch;
import aima.search.informed.SimulatedAnnealingSearch;

import java.io.*;
import java.util.*;

public class Azamon {
    public static void main(String[] args) {
        experiment3();
    }

    private static void originalExecutor(){

        int n = 100;
        double proportion = 1.2f;

        int seed = 1234;
        Paquetes packages = new Paquetes(n, seed);
        Transporte transport = new Transporte(packages, proportion, seed);

        AzamonState.packages = packages;
        AzamonState.transport = transport;
        AzamonState.storageCost = 0.25f;
        AzamonState azamon = new AzamonState(1);
        System.out.println("Initial happiness: " + azamon.getHappiness());
        System.out.println("Initial cost: " + azamon.getCost());

        Problem problem = new Problem(azamon, new AzamonSuccessorFunction4(), new AzamonGoalTest(), new AzamonHeuristicFunctionCost());
        Search search = new HillClimbingSearch();
        try {
            double startTime = System.currentTimeMillis();
            SearchAgent agent = new SearchAgent(problem, search);
            double endTime = System.currentTimeMillis();
            double duration = endTime - startTime;
            AzamonState goal = (AzamonState) search.getGoalState();
            System.out.println("Final happiness: " + goal.getHappiness());
            System.out.println("Final cost: " + goal.getCost());
            System.out.println("Time (ms): " + duration);
            printResults(search, agent);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void experiment0() {
        int n = 100;
        double proportion = 1.2f;
        for (int i = 0; i < 100000; i++) {
            Random rand = new Random();
            int seed = rand.nextInt(1000000);
            Paquetes packages = new Paquetes(n, seed);
            Transporte transport = new Transporte(packages, proportion, seed);

            AzamonState.packages = packages;
            AzamonState.transport = transport;
            AzamonState.storageCost = 0.25f;
            try {
                AzamonState azamon0 = new AzamonState(0);
            } catch (IllegalArgumentException e) {
                System.err.println("Failed to create AzamonState with method 0: " + e.getMessage());
            }
            try {
                AzamonState azamon1 = new AzamonState(1);
            } catch (IllegalArgumentException e) {
                System.err.println("Failed to create AzamonState with method 1: " + e.getMessage());
            }

            System.out.println("Iteration " + i + ": successfully tested initial state creation.");
        }

    }

    private static void experiment1(){
        int n = 100;
        double proportion = 1.2f;

        HashMap<String, Vector<Double>> map = new HashMap<>();
        Vector<Double> init_value = new Vector<Double>();
        Vector<Double> move_swap = new Vector<Double>();
        Vector<Double> move_swap2x1 = new Vector<Double>();
        Vector<Double> move_emptyOffer = new Vector<Double>();

        Vector<Double> move_swapSteps = new Vector<Double>();
        Vector<Double> move_swap2x1Steps = new Vector<Double>();
        Vector<Double> move_emptyOfferSteps = new Vector<Double>();

        Vector<Double> move_swapTime = new Vector<Double>();
        Vector<Double> move_swap2x1Time = new Vector<Double>();
        Vector<Double> move_emptyOfferTime = new Vector<Double>();

        int[] happiness = new int[1000];
        double[] cost = new double[1000];

        for (int i = 0; i < 1000; i++) {
            Random rand = new Random();
            int seed = rand.nextInt(1000000);
            Paquetes packages = new Paquetes(n, seed);
            Transporte transport = new Transporte(packages, proportion, seed);

            AzamonState.packages = packages;
            AzamonState.transport = transport;
            AzamonState.storageCost = 0.25f;
            AzamonState azamon = new AzamonState(0);

            init_value.add(azamon.getCost());

            Problem problem1 = new Problem(azamon, new AzamonSuccessorFunction(), new AzamonGoalTest(), new AzamonHeuristicFunctionCost());
            Search search1 = new HillClimbingSearch();

            try {
                double startTime = System.currentTimeMillis();
                SearchAgent agent1 = new SearchAgent(problem1, search1);
                double endTime = System.currentTimeMillis();
                double duration = endTime - startTime;
                double goal1 = ((AzamonState) search1.getGoalState()).getCost();
                cost[i] = goal1;
                happiness[i] = ((AzamonState) search1.getGoalState()).getHappiness();
                move_swap.add(goal1);
                move_swapSteps.add( (double) agent1.getActions().size());
                move_swapTime.add(duration);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            Problem problem2 = new Problem(azamon, new AzamonSuccessorFunction3(), new AzamonGoalTest(), new AzamonHeuristicFunctionCost());
            Search search2 = new HillClimbingSearch();
            try {
                double startTime = System.currentTimeMillis();
                SearchAgent agent2 = new SearchAgent(problem2, search2);
                double endTime = System.currentTimeMillis();
                double duration = endTime - startTime;
                double goal2 = ((AzamonState) search2.getGoalState()).getCost();
                move_swap2x1.add(goal2);
                move_swap2x1Steps.add( (double) agent2.getActions().size());
                move_swap2x1Time.add(duration);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            Problem problem3 = new Problem(azamon, new AzamonSuccessorFunction4(), new AzamonGoalTest(), new AzamonHeuristicFunctionCost());
            Search search3 = new HillClimbingSearch();
            try {
                double startTime = System.currentTimeMillis();
                SearchAgent agent3 = new SearchAgent(problem3, search3);
                double endTime = System.currentTimeMillis();
                double duration = endTime - startTime;
                double goal3 = ((AzamonState) search3.getGoalState()).getCost();
                move_emptyOffer.add(goal3);
                move_emptyOfferSteps.add( (double) agent3.getActions().size());
                move_emptyOfferTime.add(duration);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            System.out.println("Iteration " + i);

        }

        map.put("Initial Value", init_value);
        map.put("Move-Swap", move_swap);
        map.put("Move-Swap2x1", move_swap2x1);
        map.put("Move-EmptyOffer", move_emptyOffer);

        map.put("Move-SwapSteps", move_swapSteps);
        map.put("Move-Swap2x1Steps", move_swap2x1Steps);
        map.put("Move-EmptyOfferSteps", move_emptyOfferSteps);

        map.put("Move-SwapTime", move_swapTime);
        map.put("Move-Swap2x1Time", move_swap2x1Time);
        map.put("Move-EmptyOfferTime", move_emptyOfferTime);

        writeHashMapToCSV(map, "./output/outputExp1.csv");
    }

    private static void experiment2(){
        int n = 100;
        double proportion = 1.2f;

        HashMap<String, Vector<Double>> map = new HashMap<>();
        Vector<Double> Strat0InitValue = new Vector<Double>();
        Vector<Double> Strat1InitValue = new Vector<Double>();

        Vector<Double> Strat0 = new Vector<Double>();
        Vector<Double> Strat1 = new Vector<Double>();

        Vector<Double> Strat0Steps = new Vector<Double>();
        Vector<Double> Strat1Steps = new Vector<Double>();

        Vector<Double> Strat0Time = new Vector<Double>();
        Vector<Double> Strat1Time = new Vector<Double>();

        for (int i = 0; i < 1000; i++) {
            Random rand = new Random();
            int seed = rand.nextInt(1000000);
            Paquetes packages = new Paquetes(n, seed);
            Transporte transport = new Transporte(packages, proportion, seed);

            AzamonState.packages = packages;
            AzamonState.transport = transport;
            AzamonState.storageCost = 0.25f;
            AzamonState azamon = new AzamonState(0);

            Strat0InitValue.add(azamon.getCost());

            Problem problem1 = new Problem(azamon, new AzamonSuccessorFunction4(), new AzamonGoalTest(), new AzamonHeuristicFunctionCost());
            Search search1 = new HillClimbingSearch();

            try {
                double startTime = System.currentTimeMillis();
                SearchAgent agent1 = new SearchAgent(problem1, search1);
                double endTime = System.currentTimeMillis();
                double duration = endTime - startTime;
                double goal1 = ((AzamonState) search1.getGoalState()).getCost();

                Strat0.add(goal1);
                Strat0Steps.add( (double) agent1.getActions().size());
                Strat0Time.add(duration);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            AzamonState azamon2 = new AzamonState(1);
            Strat1InitValue.add(azamon2.getCost());
            Problem problem2 = new Problem(azamon2, new AzamonSuccessorFunction4(), new AzamonGoalTest(), new AzamonHeuristicFunctionCost());
            Search search2 = new HillClimbingSearch();
            try {
                double startTime = System.currentTimeMillis();
                SearchAgent agent2 = new SearchAgent(problem2, search2);
                double endTime = System.currentTimeMillis();
                double duration = endTime - startTime;
                double goal2 = ((AzamonState) search2.getGoalState()).getCost();
                Strat1.add(goal2);
                Strat1Steps.add( (double) agent2.getActions().size());
                Strat1Time.add(duration);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            System.out.println("Iteration " + i);

        }

        map.put("Strat0InitValue", Strat0InitValue);
        map.put("Strat1InitValue", Strat1InitValue);

        map.put("Strat0Cost", Strat0);
        map.put("Strat1Cost", Strat1);

        map.put("Strat0Steps", Strat0Steps);
        map.put("Strat1Steps", Strat1Steps);

        map.put("Strat0Time", Strat0Time);
        map.put("Strat1Time",Strat1Time);

        writeHashMapToCSV(map, "./output/outputExp2.csv");
    }

    private static void experiment3() {
        int n = 100;
        double proportion = 1.2f;

        Integer[] K = {1,5,25,50,75};
        Double[] lambda = {0.99,0.95,0.9,0.5,0.1,0.001};
        Integer[] steps = {1000, 5000, 10000};
        Integer[] stiter = {10, 50, 100};
        Random rand = new Random();
        for(int j = 0; j < steps.length;++j){
            for(int k = 0; k < stiter.length;++k) {
                for (int l = 0; l < K.length; ++l) {
                    for (int r = 0; r < lambda.length; ++r) {
                        HashMap<String, Vector<Double>> map = new HashMap<>();
                        Vector<Double> initCost = new Vector<Double>();
                        Vector<Double> costSimAnn = new Vector<Double>();
                        Vector<Double> stepsSimAnn = new Vector<Double>();
                        Vector<Double> timeSimAnn = new Vector<Double>();
                        for (int i = 0; i < 50; i++) {

                            int seed = rand.nextInt(1000000);
                            Paquetes packages = new Paquetes(n, seed);
                            Transporte transport = new Transporte(packages, proportion, seed);

                            AzamonState.packages = packages;
                            AzamonState.transport = transport;
                            AzamonState.storageCost = 0.25f;
                            AzamonState azamon = new AzamonState(0);

                            initCost.add(azamon.getCost());

                            Problem problem1 = new Problem(azamon, new AzamonSuccessorFunctionSimAnn(), new AzamonGoalTest(), new AzamonHeuristicFunctionCost());

                            Search search1 = new SimulatedAnnealingSearch(steps[j], stiter[k], K[l], lambda[r]);

                            try {
                                double startTime = System.currentTimeMillis();
                                SearchAgent agent = new SearchAgent(problem1, search1);
                                double endTime = System.currentTimeMillis();
                                double duration = endTime - startTime;
                                double goal1 = ((AzamonState) search1.getGoalState()).getCost();
                                costSimAnn.add(goal1);
                                stepsSimAnn.add((double) agent.getActions().size());
                                timeSimAnn.add(duration);
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }

                            System.out.println("Iteration " + i);
                        }

                        map.put("Initial Cost",initCost);
                        map.put("Final Cost SimAnn",costSimAnn);
                        map.put("Steps SimAnn",stepsSimAnn);
                        map.put("Time SimAnn",timeSimAnn);

                        writeHashMapToCSV(map, "./output/outputExp3_"+j+"_"+k+"_"+l+"_"+r+"_.csv");

                    }
                }

            }
        }

    }

    private static void experiment4(){
        for(int j = 0; j < 10; ++j){
            Random rand = new Random();
            int seed = rand.nextInt(1000000);

            HashMap<String, Vector<Double>> map = new HashMap<>();
            Vector<Double> Strat1InitValue = new Vector<Double>();
            Vector<Double> Strat2InitValue = new Vector<Double>();

            Vector<Double> Strat1 = new Vector<Double>();
            Vector<Double> Strat2 = new Vector<Double>();

            Vector<Double> Strat1Steps = new Vector<Double>();
            Vector<Double> Strat2Steps = new Vector<Double>();

            Vector<Double> Strat1Time = new Vector<Double>();
            Vector<Double> Strat2Time = new Vector<Double>();

            for (int i = 0; i < 30; i++) {
                int n = 100;
                double proportion = 1.2f + (double) i*0.2f;

                Paquetes packages = new Paquetes(n, seed);
                Transporte transport = new Transporte(packages, proportion, seed);

                AzamonState.packages = packages;
                AzamonState.transport = transport;
                AzamonState.storageCost = 0.25f;
                AzamonState azamon = new AzamonState(1);

                Strat1InitValue.add(azamon.getCost());

                Problem problem1 = new Problem(azamon, new AzamonSuccessorFunction4(), new AzamonGoalTest(), new AzamonHeuristicFunctionCost());
                Search search1 = new HillClimbingSearch();

                try {
                    double startTime = System.currentTimeMillis();
                    SearchAgent agent1 = new SearchAgent(problem1, search1);
                    double endTime = System.currentTimeMillis();
                    double duration = endTime - startTime;
                    double goal1 = ((AzamonState) search1.getGoalState()).getCost();

                    Strat1.add(goal1);
                    Strat1Steps.add( (double) agent1.getActions().size());
                    Strat1Time.add(duration);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Iteration " + i);
            }

            double proportion = 1.2f;
            for (int i = 0; i < 30; i++) {
                int n = 100 + 50*i;
                Paquetes packages = new Paquetes(n, seed);
                Transporte transport = new Transporte(packages, proportion, seed);

                AzamonState.packages = packages;
                AzamonState.transport = transport;
                AzamonState.storageCost = 0.25f;
                AzamonState azamon2 = new AzamonState(1);

                Strat2InitValue.add(azamon2.getCost());

                Problem problem2 = new Problem(azamon2, new AzamonSuccessorFunction4(), new AzamonGoalTest(), new AzamonHeuristicFunctionCost());
                Search search2 = new HillClimbingSearch();

                try {
                    double startTime = System.currentTimeMillis();
                    SearchAgent agent2 = new SearchAgent(problem2, search2);
                    double endTime = System.currentTimeMillis();
                    double duration = endTime - startTime;
                    double goal2 = ((AzamonState) search2.getGoalState()).getCost();

                    Strat2.add(goal2);
                    Strat2Steps.add( (double) agent2.getActions().size());
                    Strat2Time.add(duration);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Iteration " + i);
            }

            map.put("Strat1InitValue", Strat1InitValue);
            map.put("Strat2InitValue", Strat2InitValue);

            map.put("Strat1Cost", Strat1);
            map.put("Strat2Cost", Strat2);

            map.put("Strat1Steps", Strat1Steps);
            map.put("Strat2Steps", Strat2Steps);

            map.put("Strat1Time", Strat1Time);
            map.put("Strat2Time",Strat2Time);

            writeHashMapToCSV(map, "./output/outputExp4_"+seed+".csv");
        }
    }

    private static void experiment6(){
        Random rand = new Random();
        for(int l = 0; l < 30; ++l){
            System.out.println("Iteration " + l);
            int seed = rand.nextInt(1000000);

            HashMap<String, Vector<Double>> map = new HashMap<>();
            Vector<Double> Strat1InitValue = new Vector<Double>();
            Vector<Double> Strat1InitHappiness = new Vector<Double>();

            Vector<Double> Strat1 = new Vector<Double>();
            Vector<Double> Strat1Happiness = new Vector<Double>();

            Vector<Double> Strat1Time = new Vector<Double>();
            int n = 100;
            double proportion = 1.2f;

            Paquetes packages = new Paquetes(n, seed);
            Transporte transport = new Transporte(packages, proportion, seed);

            AzamonState.packages = packages;
            AzamonState.transport = transport;
            AzamonState.storageCost = 0.25f;
            AzamonState azamon = new AzamonState(1);

            Double[] pesoFelicidad = {0.1,0.2,0.3};
            Double[] pesoCoste = new Double[pesoFelicidad.length];
            for(int i = 0; i < pesoFelicidad.length; ++i){
                pesoCoste[i] = 1 - pesoFelicidad[i];
            }
            Double[] magnitudFelicidad = {50.0, 30.0, 10.0};
            Double[] magnitudCoste = {1000.0, 1200.0, 800.0};

            for(int j = 0; j < pesoFelicidad.length; ++j){
                for (int i = 0; i < magnitudFelicidad.length; i++) {
                    for (int k = 0; k < magnitudCoste.length; k++) {
                        Strat1InitValue.add(azamon.getCost());
                        Strat1InitHappiness.add( (double) azamon.getHappiness());

                        Problem problem1 = new Problem(azamon, new AzamonSuccessorFunction4(), new AzamonGoalTest(),
                        new AzamonHeuristicFunctionCostAndHappiness(
                            pesoFelicidad[j],
                            pesoCoste[j],
                            magnitudFelicidad[i],
                            magnitudCoste[k]
                        ));
                        Search search1 = new HillClimbingSearch();

                        try {
                            double startTime = System.currentTimeMillis();
                            SearchAgent agent1 = new SearchAgent(problem1, search1);
                            double endTime = System.currentTimeMillis();
                            double duration = endTime - startTime;
                            AzamonState goal1 = ((AzamonState) search1.getGoalState());

                            Strat1Happiness.add((double)goal1.getHappiness());
                            Strat1.add(goal1.getCost());
                            Strat1Time.add(duration);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }

                    }
                }
            }
            map.put("Strat1InitValue", Strat1InitValue);

            map.put("Strat1Cost", Strat1);

            map.put("Strat1InitHappiness", Strat1InitHappiness);

            map.put("Strat1Happiness", Strat1Happiness);

            map.put("Strat1Time", Strat1Time);

            writeHashMapToCSV(map, "./output/outputExp6_"+seed+".csv");
        }
    }

    private static void experiment7(){
        Random rand = new Random();
        for(int l = 0; l < 30; ++l){
            System.out.println("Iteration " + l);
            int seed = rand.nextInt(1000000);

            HashMap<String, Vector<Double>> map = new HashMap<>();
            Vector<Double> Strat1InitValue = new Vector<Double>();
            Vector<Double> Strat1InitHappiness = new Vector<Double>();

            Vector<Double> Strat1 = new Vector<Double>();
            Vector<Double> Strat1Happiness = new Vector<Double>();

            Vector<Double> Strat1Time = new Vector<Double>();
            int n = 100;
            double proportion = 1.2f;

            Paquetes packages = new Paquetes(n, seed);
            Transporte transport = new Transporte(packages, proportion, seed);

            AzamonState.packages = packages;
            AzamonState.transport = transport;
            AzamonState.storageCost = 0.25f;
            AzamonState azamon = new AzamonState(1);

            Double[] pesoFelicidad = {0.1,0.2,0.3};
            Double[] pesoCoste = new Double[pesoFelicidad.length];
            for(int i = 0; i < pesoFelicidad.length; ++i){
                pesoCoste[i] = 1 - pesoFelicidad[i];
            }
            Double[] magnitudFelicidad = {50.0, 30.0, 10.0};
            Double[] magnitudCoste = {1000.0, 1200.0, 800.0};

            for(int j = 0; j < pesoFelicidad.length; ++j){
                for (int i = 0; i < magnitudFelicidad.length; i++) {
                    for (int k = 0; k < magnitudCoste.length; k++) {
                        Strat1InitValue.add(azamon.getCost());
                        Strat1InitHappiness.add( (double) azamon.getHappiness());

                        Problem problem1 = new Problem(azamon, new AzamonSuccessorFunctionSimAnn(), new AzamonGoalTest(),
                                new AzamonHeuristicFunctionCostAndHappiness(
                                        pesoFelicidad[j],
                                        pesoCoste[j],
                                        magnitudFelicidad[i],
                                        magnitudCoste[k]
                                ));
                        Search search1 = new SimulatedAnnealingSearch(10000,100,1,0.90);

                        try {
                            double startTime = System.currentTimeMillis();
                            SearchAgent agent1 = new SearchAgent(problem1, search1);
                            double endTime = System.currentTimeMillis();
                            double duration = endTime - startTime;
                            AzamonState goal1 = ((AzamonState) search1.getGoalState());

                            Strat1Happiness.add((double)goal1.getHappiness());
                            Strat1.add(goal1.getCost());
                            Strat1Time.add(duration);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }

                    }
                }
            }
            map.put("Strat1InitValue", Strat1InitValue);

            map.put("Strat1Cost", Strat1);

            map.put("Strat1InitHappiness", Strat1InitHappiness);

            map.put("Strat1Happiness", Strat1Happiness);

            map.put("Strat1Time", Strat1Time);

            writeHashMapToCSV(map, "./output/outputExp7_"+seed+".csv");
        }
    }

    private static void printInstrumentation(Properties properties) {
        Iterator keys = properties.keySet().iterator();
        while (keys.hasNext()) {
            String key = (String) keys.next();
            String property = properties.getProperty(key);
            System.out.println(key + " : " + property);
        }

    }

    private static void printActions(List actions) {
        for (int i = 0; i < actions.size(); i++) {
            String action = (String) actions.get(i);
            System.out.println(action);
        }
    }

    private static void printResults(Search search, SearchAgent agent) {
        System.out.println("Actions");
        printActions(agent.getActions());
        System.out.println("Instrumentation");
        printInstrumentation(agent.getInstrumentation());
        AzamonState goal = (AzamonState) search.getGoalState();
        System.out.println("Final cost: " + goal.getCost());
    }

    public static void writeHashMapToCSV(HashMap<String, Vector<Double>> map, String filePath) {
        FileWriter writer = null;

        try {
            writer = new FileWriter(filePath);

            StringBuilder header = new StringBuilder();
            for (String key : map.keySet()) {
                header.append(key).append(",");
            }

            header.setLength(header.length() - 1);
            header.append("\n");
            writer.append(header.toString());

            int maxRows = 0;
            for (Vector<Double> values : map.values()) {
                if (values.size() > maxRows) {
                    maxRows = values.size();
                }
            }

            for (int i = 0; i < maxRows; i++) {
                StringBuilder row = new StringBuilder();
                for (String key : map.keySet()) {
                    Vector<Double> values = map.get(key);
                    if (i < values.size()) {
                        row.append(values.get(i)).append(",");
                    } else {
                        row.append(",");
                    }
                }
                row.setLength(row.length() - 1);
                row.append("\n");
                writer.append(row.toString());
            }

            System.out.println("CSV file written successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (writer != null) {
                    writer.flush();
                    writer.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}

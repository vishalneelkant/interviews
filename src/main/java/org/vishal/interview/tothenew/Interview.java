package org.vishal.interview.tothenew;

import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Interview {

    public static class Country{
        public String countryName;
        public List<State> states;
    }


    public static class State{
        public String stateName;
        public int population;

        public String getStateName() {
            return stateName;
        }

        public void setStateName(String stateName) {
            this.stateName = stateName;
        }
    }


    public static void main(String[] args) {
        Country country1 = new Country();
        country1.countryName = "India";
        State state1 = new State();
        state1.stateName = "Haryana";
        state1.population = 1500;

        State state2 = new State();
        state2.stateName = "Rajashtan";
        state2.population = 900;

        State state3 = new State();
        state3.stateName = "Gujarat";
        state3.population = 900;
        country1.states = List.of(state1,state2,state3);

        Country country2 = new Country();
        country2.countryName = "America";
        State state4 = new State();
        state4.stateName = "Texas";
        state4.population = 1300;

        State state5 = new State();
        state5.stateName = "California";
        state5.population = 1400;

        State state6 = new State();
        state6.stateName = "Florida";
        state6.population = 1500;
        country2.states = List.of(state4,state5,state6);

        List<Country> countryList =  List.of(country1,country2);
        String highestPopulatedState = countryList.stream()
                .flatMap(country -> country.states.stream())
                        .max(Comparator.comparingInt(state -> state.population))
                .get()
                .stateName;

        System.out.println(highestPopulatedState);


        List<String> highestPopulatedStates = countryList.stream()
                .flatMap(country -> country.states.stream())
                .collect(Collectors.groupingBy(
                        state -> state.population,
                        TreeMap::new,
                        Collectors.mapping(State::getStateName, Collectors.toList())
                ))
                .lastEntry()
                .getValue();

        System.out.println(highestPopulatedStates);
    }
}





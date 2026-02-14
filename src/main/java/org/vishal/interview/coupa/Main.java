package org.vishal.interview.coupa;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ArrayList listOfStates=new ArrayList();
        listOfStates.add("Madhya Pradesh");
        listOfStates.add("Maharastra");
        listOfStates.add("Gujrat");

        Country country=new Country("India",listOfStates);
        listOfStates.add("Rajasthan");
        listOfStates.add("Rajasthan");
        country.getListOfStates().add("Kerala");
        System.out.println("Country : "+country.getCountryName());
        System.out.println("List of states : "+country.getListOfStates());
    }

}

final class Country{

    private final String countryName;
    private List<String> listOfStates;

    public Country(String countryName,List<String> listOfStates) {
        super();
        this.countryName = countryName;
        this.listOfStates = Collections.unmodifiableList(new ArrayList<>(listOfStates));

    }

    public String getCountryName() {
        return countryName;
    }

    public List<String> getListOfStates() {
        return listOfStates;
    }

}

class Singleton implements Serializable, Cloneable {
    private static Singleton instance = null;

    private Singleton(){}

    public static Singleton getInstance(){

        if(instance==null){
            synchronized (Singleton.class){
                instance = new Singleton();
            }
        }

        return instance;
    }

    public Object readResolve(){
        return this;
    }

    @Override
    public Object clone(){
        return this;
    }
}

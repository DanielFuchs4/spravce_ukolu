package com.example.demo;

public class Ukol {

    private String name;
    private String predmet;
    private Boolean splneno;
    private String obtiznost;

    public void setName(String name) {
        this.name = name;
    }

    public void setPredmet(String predmet) {
        this.predmet = predmet;
    }

    public void setSplneno(Boolean splneno) {
        this.splneno = splneno;
    }

    public void setObtiznost(String obtiznost) {
        this.obtiznost = obtiznost;
    }

    public String getName() {
        return name;
    }

    public String getPredmet() {
        return predmet;
    }

    public Boolean getSplneno() {
        return splneno;
    }

    public String getObtiznost() {
        return obtiznost;
    }

    @Override
    public String toString(){
        return "Jméno: "+name+", Předmět: "+predmet+", Obtížnost: "+obtiznost+", Splněno: "+splneno;
    };

}

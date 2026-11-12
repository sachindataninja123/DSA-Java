package OOPS;

class Pokemon2{
    int power;
    String type;

    Pokemon2(int power, String type){
        this.power = power;
        this.type = type;
    }
    Pokemon2(){

    }
    void print(){ // Getter
        System.out.println(power + " " + type);
    }
}

class StrongPokemon extends Pokemon2{
    int speed;
}

class LegendaryPokemon extends Pokemon2{
    String ability;
}

class GodPokemon extends LegendaryPokemon{
    char tag;
}

public class Inheritance {
    static void main(String[] args) {
        Pokemon2 pikachu = new Pokemon2(20, "flyINaIR");
        pikachu.type = "Normal";

        pikachu.print();

        LegendaryPokemon newtwo = new LegendaryPokemon();
        newtwo.ability = "Pressure";

        newtwo.print();
        System.out.println(newtwo.ability);

        GodPokemon dialga = new GodPokemon();
        dialga.ability = "SWIM";
    }
}

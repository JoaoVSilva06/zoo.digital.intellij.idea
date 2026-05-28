import br.edu.atitus.joao_vitor_da_silva.zoo_digital.animais.Cachorro;
import br.edu.atitus.joao_vitor_da_silva.zoo_digital.animais.Gato;
import br.edu.atitus.joao_vitor_da_silva.zoo_digital.animais.Golfinho;
import br.edu.atitus.joao_vitor_da_silva.zoo_digital.especies.Animal;

import java.util.ArrayList;
import java.util.List;

void main() {

    //Math --- é uma váriavel que aponta para um objeto??
    //Math.sqrt(25);

    
    IO.println("Zoo Digital");

    IO.println("Números de Animais no Ínicio: " + Animal.getContador());


    Animal toto = new Cachorro("Totó", 5);
    Animal ariel = new Gato("Ariel", 8);
    Animal flipper = new Golfinho("Flipper", 20);

    List<Animal> animals = new ArrayList<>();
    animais.add(toto);
    animais.add(ariel);
    animais.add(flipper);

    listarAnimais(animals);

    IO.println("Numerous de Animals no Final: " + Animal.getContador());
}

void listarAnimais(List<Animal> animais) {
    for (Animal animal : animais) {
        IO.println(animal.toString());
        animal.comer(); // De qual classe o método comer() será invocado?
                        // Depende do tipo concreto do objeto
        animal.emitirSom();
    }
}
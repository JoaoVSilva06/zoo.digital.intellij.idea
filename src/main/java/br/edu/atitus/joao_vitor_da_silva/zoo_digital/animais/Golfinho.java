package br.edu.atitus.joao_vitor_da_silva.zoo_digital.animais;

import br.edu.atitus.interfaces.Nado;
import br.edu.atitus.joao_vitor_da_silva.zoo_digital.especies.Mamífero;

public final class Golfinho extends Mamífero implements Nado{
    public Golfinho(String nome, Integer idade) {
        super(nome, idade, false);
    }
    @Override
    public void comer() {
        this.comer("peixes");
    }
    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está assobiando!");
    }
    @Override
    public void nadar() {
        IO.println(this.getNome() + " está nadando feliz!");
    }
}
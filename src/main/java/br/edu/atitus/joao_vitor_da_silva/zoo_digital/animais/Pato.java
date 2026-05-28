package br.edu.atitus.joao_vitor_da_silva.zoo_digital.animais;

import br.edu.atitus.interfaces.Corrida;
import br.edu.atitus.interfaces.Nado;
import br.edu.atitus.interfaces.Voo;
import br.edu.atitus.joao_vitor_da_silva.zoo_digital.especies.Ave;

public class Pato extends Ave implements Corrida, Nado, Voo {

    public Pato(String nome, Integer idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override
    public void voar() {
        IO.println(this.getNome() + " está voando em migração para o Sul!");
    }

    @Override
    public void nadar() {
        IO.println(this.getNome() + " está nadando elegantemente!");
    }

    @Override
    public void correr() {
        IO.println(this.getNome() + " está correndo todo atrapalhado!");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está gransnando!");
    }
    
}

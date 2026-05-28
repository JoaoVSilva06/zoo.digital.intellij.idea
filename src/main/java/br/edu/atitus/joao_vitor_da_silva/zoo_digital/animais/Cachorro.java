package br.edu.atitus.joao_vitor_da_silva.zoo_digital.animais;

import br.edu.atitus.interfaces.Corrida;
import br.edu.atitus.interfaces.Nado;
import br.edu.atitus.joao_vitor_da_silva.zoo_digital.especies.Mamífero;

public final class Cachorro extends Mamífero implements Corrida, Nado{
    public Cachorro(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("ração");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está latindo!");
    }

    @Override
    public void nadar() {
        IO.println(this.getNome() + " está nadando estilo cachorrinho!");
    }

    @Override
    public void correr() {
        IO.println(this.getNome() + " está correndo por todo o pátio!");
    }
    
}

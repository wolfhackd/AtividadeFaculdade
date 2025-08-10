public class Quarto {
    private int numero;
    private double precoDiaria;
    private boolean disponivel;

    public Quarto(int numero, double precoDiaria) {
        this.numero = numero;
        this.precoDiaria = precoDiaria;
        this.disponivel = true;
    }

    public int getNumero() {
        return this.numero;
    }

    public double getPrecoDiaria() {
        return this.precoDiaria;
    }

    public void reservar() {
        disponivel = false;
    }

    //Adicionei isso pois o atributo disponivel na linha 4 é privado(inacessivel diretamente)
    public boolean isDisponivel() {
        return disponivel;
    }

    public void liberar() {
        if (!disponivel) {
            disponivel = true;
        } else {
            System.out.println("Quarto já está disponível.");
        }
    }

    
    //Isso sobreescreve o objeto principal e faz imprimir sem ser uma referência
    @Override
    public String toString() {
        return "Quarto número " + numero + ", preço da diária: " + precoDiaria + ", disponível: " + disponivel;
    }
}
import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private String nome;
    private String endereco;
    private List<Quarto> quartos;

    public Hotel(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.quartos = new ArrayList<>();
    }

    public List<Quarto> listarQuartos() {
        return quartos;
    }

    public void adicionarQuarto(Quarto quarto) {
        // quartos = new ArrayList<>();   <----- Só apagar essa linha pois o ArrayList já é definido na linha 13
        quartos.add(quarto);
    }

    public void removerQuarto(Quarto quarto) {
        quartos.remove(quarto);
    }

    public Quarto buscarQuarto(int numero){
        // for(int i = 1; i < this.quartos.size(); i++){ //<-- Erro no começo de index
        for(int i = 0; i < this.quartos.size(); i++){
            if(this.quartos.get(i).getNumero() == numero){
                // return this.quartos.get(numero); //No lugar de número entra o indice e não o número
                return this.quartos.get(i);
            }
        }
        return null;
    }
}

import java.util.List;

public class App {

  public static void imprimirDisponiveis(List<Quarto> listaDeQuartos) {
    //Tenho que printar o números dos quartos vazios
        //Vou ter que percorrer a lista(ou seja um "for")
        System.out.println("Quartos disponíveis:");
        for(int i = 0; i < listaDeQuartos.size(); i++){
          if(listaDeQuartos.get(i).isDisponivel() == true){
            System.out.println(listaDeQuartos.get(i).getNumero());
          }
        }
  }

   public static void main(String[] args) throws Exception {


        //Hotéis
        Hotel cabareFamiliar = new Hotel("cabareFamiliar", "Logo ali");
        // Hotel mamaminha = new Hotel("mamaminha", "Logo ali");

        //Quartos
        Quarto vinte = new Quarto(20, 100.00);
        Quarto dez = new Quarto(10, 100.00);
        Quarto cinco = new Quarto(5, 100.00);

        //Adicionando os quartos ao hotel
        cabareFamiliar.adicionarQuarto(vinte);
        cabareFamiliar.adicionarQuarto(dez);
        cabareFamiliar.adicionarQuarto(cinco);

        //Atenção
        //Esse Método adicionar quarto tem um problema
        //O b.o. de só aparecer o ultimo quarto é culpa dele
        //Ele recria a lista de quartos toda ver que adiciona um quarto novo
        //Linha 20, função adicionarQuartos do arquivo Hotel

        //Lista dos quartos
        List<Quarto> listaDeQuartos = cabareFamiliar.listarQuartos();

        //------------- Área de testes =3 --------------------------

        //Perguntando diária
        System.out.println("Valor da diária: " + dez.getPrecoDiaria());

        //Reservando quartos (Pra testes)
        vinte.reservar();

        //Função que criei para gerar quartos livre no console
        imprimirDisponiveis(listaDeQuartos);
        
        //printanto novamente
        imprimirDisponiveis(listaDeQuartos);

        //Essa função abaixo retorna um objeto o console só imprime a referência
        //Eu corrigi isso no final do arquivo Quarto
        System.out.println(cabareFamiliar.buscarQuarto(20));
        
        //Atenção
        //Isso é outro erro lá no arquivo Hotel na função buscarQuarto o for começa em um
        //Mas toda lista começa no índice 0, ou seja se houver apenas um resultado nunca será
        //achado. Exemplo: Buscamos o quarto de número 20 a função retorna = [20,10,5]
        //Posições 0,1,2(20,10,5)

        //Criando Cliente
        Reserva mauro = new Reserva(cinco, "Mauro Leal", 5);

        //Valor dos dias que quero(Já passados na instância acima)
        System.out.println(mauro.calcularValor());

        //Confirmando reserva
        mauro.confirmarReserva();
        //Esse ultimo não retorna nada então pra saber se funcionou é só chamar a função de imprimir
        imprimirDisponiveis(listaDeQuartos);
    }}

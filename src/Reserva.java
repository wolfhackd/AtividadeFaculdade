public class Reserva {

    private Quarto quarto;
    private String nomeCliente;
    private int dias;

    public Reserva(Quarto quarto, String nomeCliente, int dias) {
        this.quarto = quarto;
        this.nomeCliente = nomeCliente;
        this.dias = dias;
    }

    public double calcularValor() {
        return quarto.getPrecoDiaria() * dias;
    }

    public void confirmarReserva() {
        quarto.reservar();
    }
}
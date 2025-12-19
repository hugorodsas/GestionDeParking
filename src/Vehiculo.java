public abstract class Vehiculo {
    protected String matricula;
    protected String tipo;
    protected String FechaHora;
    protected String HoraEntrada;
    protected double tarifaBase=2.0;

    public Vehiculo(String matricula, String FechaHora, String HoraEntrada) {
        this.matricula = matricula;
        this.FechaHora = FechaHora;
        this.HoraEntrada = HoraEntrada;
    }

    public String getMatricula() {
        return matricula;
    }

    public abstract double CalcularTarifa(int HoraEntrada);

    @Override
    public String toString() {
        return tipo + " - Matreicula: " + matricula +
                " Fecha Entrada: " + FechaHora +
                " Hora Entrada: " + HoraEntrada;
    }
}

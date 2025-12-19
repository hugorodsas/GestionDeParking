public class Coche extends Vehiculo{
    public Coche(String matricula, String FechaHora, String HoraEntrada) {
        super(matricula, FechaHora, HoraEntrada);
        this.tipo = "Coche";
    }

    @Override
    public double CalcularTarifa(int HoraEntrada) {
        return tarifaBase*HoraEntrada;
    }
}

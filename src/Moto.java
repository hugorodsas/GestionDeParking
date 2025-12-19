public class Moto extends Vehiculo {
    public Moto(String matricula, String FechaHora, String HoraEntrada) {
        super(matricula, FechaHora, HoraEntrada);
        this.tipo = "Moto";
    }

    @Override
    public double CalcularTarifa(int HoraEntrada) {
        double total = tarifaBase*HoraEntrada;
        return total*0.8;
    }
}

public class Parking {
    private Vehiculo [] plazas;
    private int capacidad;

    public Parking(int capacidad) {
        this.capacidad = capacidad;
        plazas = new Vehiculo[capacidad];
    }

    public void registroEntrada(Vehiculo vehiculo) throws ParkingLlenoException,MatriculaInvalidaException,MatriculaRepetidaException{
        if (vehiculo.getMatricula()==null || vehiculo.getMatricula().isEmpty()){
            throw new MatriculaInvalidaException("Matricula Invalida");
        }
        for (Vehiculo v : plazas) {
            if (v !=null && v.getMatricula().equals(vehiculo.getMatricula())) {
                throw new MatriculaRepetidaException("Matricula Repetida");
            }
        }
        for (int i = 0; i<capacidad; i++){
            if (plazas[i]==null){
                plazas[i]=vehiculo;
                return;
            }
        }
        throw new ParkingLlenoException("Parking Lleno");
    }

    public double registrarSalida(String matricula, int horas) throws VehiculoNoEncontradoException{
        for (int i = 0; i<capacidad; i++){
            if (plazas[i] !=null && plazas[i].getMatricula().equals(matricula)){
                Vehiculo vehiculo = plazas[i];
                plazas[i]=null;

                return vehiculo.CalcularTarifa(horas);
            }
        }
        throw new VehiculoNoEncontradoException("Vehiculo no encontrado");
    }
    public int plazasLibres(){
        int Libres = 0;
        for (Vehiculo vehiculo : plazas) if (vehiculo==null) Libres++;
        return Libres;
    }
    public int plazasOcupadas(){
        return capacidad - plazasLibres();
    }
    public void listarVehiculos(){
        for (Vehiculo vehiculo : plazas) {
            if (vehiculo!=null) System.out.println(vehiculo);
        }
    }
}

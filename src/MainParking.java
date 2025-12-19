class MainParking {
    public static void main(String[] args) {
        Parking parking = new Parking(25);

        try {
            parking.registroEntrada(new Coche("1496ETR", "21/8/2005", "20:00"));
            parking.registroEntrada(new Coche("9185YTY", "16/7/2010", "16:00"));

            System.out.println("==========Estado del Parking===============");
            parking.listarVehiculos();

            System.out.println("\n Plazas ocupadas: " + parking.plazasOcupadas());
            System.out.println("\n Plazas libres: " + parking.plazasLibres());

            System.out.println("Salidas del vehiculo 1496ETR (3 horas)...");
            double precio= parking.registrarSalida("1496ETR", 3);
            System.out.println("Precio final " + precio + "€");

            System.out.println("==========Estado tras salida===============");
            parking.listarVehiculos();
        }catch(Exception e){
            System.out.println("Error" + e.getMessage());
        }
    }
}

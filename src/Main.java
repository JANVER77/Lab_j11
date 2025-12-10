public class Main {
    public static void main(String[] args) {
        EmpleadoSueldoFijo empSalFijo = new EmpleadoSueldoFijo();
        EmpleadoPorHoras  empSalHoras = new EmpleadoPorHoras("Pepe", 123, "horas", 50000, 100 );

        empSalFijo.setNombre("cesar");
        empSalFijo.setCodigo(852);
        empSalFijo.setTipo("horas");
        empSalFijo.setSalarioMes(1500000);
        empSalFijo.setMesesTrabajados(6);



        empSalFijo.calcularSalario();
        empSalHoras.calcularSalario();

    }
}

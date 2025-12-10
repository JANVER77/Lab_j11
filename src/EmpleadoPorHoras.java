public class EmpleadoPorHoras extends Empleado{
    private int salarioHora;
    private int horasTrabajadas;

    public EmpleadoPorHoras(){

    }

    public EmpleadoPorHoras(String nombre, int codigo, String tipo, int salarioHora, int horasTrabajadas) {
        super(nombre, codigo, tipo);
        this.salarioHora = salarioHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    public int getSalarioHora() {
        return salarioHora;
    }

    public void setSalarioHora(int salarioHora) {
        this.salarioHora = salarioHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public void calcularSalario(){
        int totalPago;
        super.calcularSalario();
        totalPago = horasTrabajadas * salarioHora;
        System.out.println("El salario de " + nombre + " con codigo " + codigo + " y tipo de contrato " + tipo + " ha trabajado " + horasTrabajadas + " horas totalizando un pago de " + totalPago);
    }
}

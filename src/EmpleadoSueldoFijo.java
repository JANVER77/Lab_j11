public class EmpleadoSueldoFijo extends Empleado {
    private int salarioMes;
    private int mesesTrabajados;


    public EmpleadoSueldoFijo(){

    }

    public EmpleadoSueldoFijo(String nombre, int codigo, String tipo, int salarioMes, int mesesTrabajados ) {
        super(nombre, codigo, tipo);
        this.salarioMes = salarioMes;
        this.mesesTrabajados = mesesTrabajados;
    }

    public EmpleadoSueldoFijo(String nombre, double codigo, String tipo, double salarioMes, double mesesTrabajados){
        super(nombre, (int) codigo, tipo);
        this.salarioMes = (int) salarioMes;
        this.mesesTrabajados = (int) mesesTrabajados;
    }

    public int getSalarioMes() {
        return salarioMes;
    }

    public void setSalarioMes(int salarioMes) {
        this.salarioMes = salarioMes;
    }

    public int getMesesTrabajados() {
        return mesesTrabajados;
    }

    public void setMesesTrabajados(int mesesTrabajados) {
        this.mesesTrabajados = mesesTrabajados;
    }

    @Override
    public void calcularSalario(){
        int totalPago;
        super.calcularSalario();
        totalPago = mesesTrabajados * salarioMes;
        System.out.println("El salario de " + nombre + " con codigo " + codigo + " y tipo de contrato " + tipo + " ha trabajado " + mesesTrabajados + " meses totalizando un pago de " + totalPago);
    }
}

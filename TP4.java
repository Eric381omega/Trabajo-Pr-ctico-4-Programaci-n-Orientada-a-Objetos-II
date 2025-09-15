public class TP5 {
    public static void main(String[] args) {
        Empleado e1 = new Empleado(1, "Carlos Pérez", "Gerente", 50000);
        Empleado e2 = new Empleado(2, "María López", "Contadora", 40000);

        Empleado e3 = new Empleado("Juan Gómez", "Analista");
        Empleado e4 = new Empleado("Ana Torres", "Diseñadora");

        e1.actualizarSalario(10);
        e2.actualizarSalario(5000);
        e3.actualizarSalario(15);
        e4.actualizarSalario(3000);

        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println(e4);

        System.out.println("\nTotal de empleados creados: " + Empleado.mostrarTotalEmpleados());
    }
}

class Empleado {
    private int id;
    private String nombre;
    private String puesto;
    private double salario;

    private static int totalEmpleados = 0;

    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
    }

    public Empleado(String nombre, String puesto) {
        this.id = ++totalEmpleados;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 30000.0;
    }

    public void actualizarSalario(double porcentaje) {
        this.salario += this.salario * (porcentaje / 100);
    }

    public void actualizarSalario(int cantidadFija) {
        this.salario += cantidadFija;
    }

    @Override
    public String toString() {
        return "Empleado { " +
                "ID=" + id +
                ", Nombre='" + nombre + '\'' +
                ", Puesto='" + puesto + '\'' +
                ", Salario=" + salario +
                " }";
    }

    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
}

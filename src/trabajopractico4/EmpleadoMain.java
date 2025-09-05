
package trabajopractico4;

public class EmpleadoMain {
    public static void main(String[] args) {
        // Instanciar varios objetos usando ambos constructores
        Empleado emp1 = new Empleado(1, "Federico Almuina", "Desarrollador", 2500.0);
        Empleado emp2 = new Empleado("Leonel Messi", "Futbolista");
        Empleado emp3 = new Empleado("Luke Skywalker", "Jedi");
        
        // Aplicar métodos actualizarSalario sobre distintos empleados
        emp1.actualizarSalario(5.0); // 5% de aumento
        emp2.actualizarSalario(20000); // Aumento fijo de $20000
        
        // Imprimir información de cada empleado con toString()
        System.out.println("===> INFORMACIÓN DE EMPLEADOS <===");
        System.out.println(emp1.toString());
        System.out.println(emp2.toString());
        System.out.println(emp3.toString());
        
        // Mostrar el total de empleados creados
        System.out.println("\nTotal de empleados en la empresa: " + 
                          Empleado.mostrarTotalEmpleados());
        
        // Proba de otros escenarios
        System.out.println("\n===> TESTEAMOS OTRAS VARIANTES <===");
        Empleado emp4 = new Empleado("Gandalf", "Mago");
        emp4.actualizarSalario(10.0); // 10% de aumento
        emp4.actualizarSalario(15000); // Aumento fijo de $15000 
        
        Empleado emp5 = new Empleado("Marty Friedman", "Guitarrista");
        emp5.actualizarSalario(15.0); // 15% de aumento
        emp5.actualizarSalario(25000); // Aumento fijo de $25000 
        
        System.out.println(emp4.toString());
        System.out.println(emp5.toString());
        System.out.println("Total actualizado: " + Empleado.mostrarTotalEmpleados());
    }
}

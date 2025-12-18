public class Main {
    public static void main(String[] args) {

        empleado dao = new empleado();

       
        dao.insertarEmpleado("Ana Perez", "Recursos Humanos");
        dao.insertarEmpleado("Luis Mora", "Contabilidad");
        dao.insertarEmpleado("Carlos Gomez", "Ventas");

        
        dao.listarEmpleados();
    }
}

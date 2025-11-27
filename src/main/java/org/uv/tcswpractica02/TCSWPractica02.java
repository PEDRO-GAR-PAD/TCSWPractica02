package org.uv.tcswpractica02;

import javax.swing.JOptionPane;
import java.util.logging.Logger;
import java.util.List;
import java.util.logging.Level;

/**
 *
 * @author pedro
 */
public class TCSWPractica02 {

    private static final DAOEmpleado dao = new DAOEmpleado();
    public static final Logger logger = Logger.getLogger(TCSWPractica02.class.getName());

    public static void main(String[] args) {
        DAOEmpleado dao =new DAOEmpleado();
        PojoEmpleado pojo=new PojoEmpleado();
        pojo.setClave(10);
        pojo.setNombre("Gabriel");
        pojo.setDireccion("av. 11");
        pojo.setTelefono("77777");
        boolean res=dao.guardar(pojo);
        if(res)
            Logger.getLogger(DAOEmpleado.class.getName()).log(Level.SEVERE, null, "Se guardo");
        else
            Logger.getLogger(DAOEmpleado.class.getName()).log(Level.SEVERE, null, "No se guardo");
    }

    public static void mostrarMenu() {
        String[] opciones = {
            "1. Buscar empleado por ID",
            "2. Agregar nuevo empleado",
            "3. Mostrar todos los empleados",
            "4. Modificar empleado",
            "5. Eliminar empleado",
            "6. Salir"
        };

        int opcion;

        do {
            String input = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione una opción:",
                    "Menú de Empleados",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (input == null || input.equals(opciones[5])) {
                break;
            }

            opcion = Integer.parseInt(input.substring(0, 1));

            switch (opcion) {
                case 1:
                    buscarEmpleadoPorID();
                    break;
                case 2:
                    agregarEmpleado();
                    break;
                case 3:
                    mostrarTodos();
                    break;
                case 4:
                    modificarEmpleado();
                    break;
                case 5:
                    eliminarEmpleado();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");
                    break;
            }

        } while (true);
    }

    private static void buscarEmpleadoPorID() {
        try {
            Long id = Long.parseLong(JOptionPane.showInputDialog("Ingrese la clave del empleado:"));
            PojoEmpleado empleado = dao.findByID(id);

            if (empleado != null) {
                JOptionPane.showMessageDialog(null, "Empleado encontrado:\n"
                        + "Clave: " + empleado.getClave() + "\n"
                        + "Nombre: " + empleado.getNombre() + "\n"
                        + "Dirección: " + empleado.getDireccion() + "\n"
                        + "Teléfono: " + empleado.getTelefono());
            } else {
                JOptionPane.showMessageDialog(null, "Empleado no encontrado.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Clave solo permite numeros");
        }
    }

    private static void agregarEmpleado() {
        try {
            Long clave = Long.parseLong(JOptionPane.showInputDialog("Ingrese la clave del empleado:"));
            String nombre = JOptionPane.showInputDialog("Ingrese el nombre:");
            String direccion = JOptionPane.showInputDialog("Ingrese la dirección:");
            String telefono = JOptionPane.showInputDialog("Ingrese el teléfono:");

            PojoEmpleado nuevo = new PojoEmpleado(clave, nombre, direccion, telefono);
            boolean guardado = dao.guardar(nuevo);

            if (guardado) {
                JOptionPane.showMessageDialog(null, "Empleado guardado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo guardar el empleado.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al ingresar los datos.");
        }
    }

    private static void mostrarTodos() {
        List<PojoEmpleado> empleados = dao.findAll();

        if (empleados != null && !empleados.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (PojoEmpleado e : empleados) {
                sb.append("Clave: ").append(e.getClave())
                        .append(", Nombre: ").append(e.getNombre())
                        .append(", Dirección: ").append(e.getDireccion())
                        .append(", Teléfono: ").append(e.getTelefono())
                        .append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        } else {
            JOptionPane.showMessageDialog(null, "No hay empleados registrados.");
        }
    }

    private static void modificarEmpleado() {
        try {
            Long clave = Long.parseLong(JOptionPane.showInputDialog("Ingrese la clave del empleado a modificar:"));
            PojoEmpleado existente = dao.findByID(clave);

            if (existente == null) {
                JOptionPane.showMessageDialog(null, "Empleado no encontrado.");
                return;
            }

            String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", existente.getNombre());
            String nuevaDireccion = JOptionPane.showInputDialog("Nueva dirección:", existente.getDireccion());
            String nuevoTelefono = JOptionPane.showInputDialog("Nuevo teléfono:", existente.getTelefono());

            PojoEmpleado modificado = new PojoEmpleado(clave, nuevoNombre, nuevaDireccion, nuevoTelefono);
            dao.modificar(modificado, clave);

            JOptionPane.showMessageDialog(null, "Empleado modificado exitosamente.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Clave inválida.");
        }
    }

    private static void eliminarEmpleado() {
        try {
            Long clave = Long.parseLong(JOptionPane.showInputDialog("Ingrese la clave del empleado a eliminar:"));
            PojoEmpleado eliminado = dao.eliminar(clave);

            if (eliminado != null) {
                JOptionPane.showMessageDialog(null, "Empleado eliminado.");
            } else {
                JOptionPane.showMessageDialog(null, "Empleado no encontrado o no se pudo eliminar.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Clave inválida.");
        }
    }
}

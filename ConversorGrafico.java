import javax.swing.JOptionPane;

public class ConversorGrafico {
    public static void main(String[] args) {
        boolean continuar = true;

        while (continuar) {
            // Ventana de menú principal
            String[] opciones = {"Convertir Metros", "Salir"};
            int seleccion = JOptionPane.showOptionDialog(null, 
                    "Seleccione una opción", 
                    "Conversor de Unidades", 
                    JOptionPane.DEFAULT_OPTION, 
                    JOptionPane.INFORMATION_MESSAGE, 
                    null, opciones, opciones[0]);

            if (seleccion == 0) {
                // Ventana de entrada de datos
                String input = JOptionPane.showInputDialog("Ingrese la cantidad en metros:");

                try {
                    if (input != null) {
                        double metros = Double.parseDouble(input);

                        // Validación de números negativos
                        if (metros < 0) {
                            JOptionPane.showMessageDialog(null, 
                                "Error: No se permiten distancias negativas.", 
                                "Error de Validación", 
                                JOptionPane.ERROR_MESSAGE);
                        } else {
                            double centimetros = metros * 100;
                            JOptionPane.showMessageDialog(null, 
                                metros + " metros equivalen a " + centimetros + " cm.", 
                                "Resultado", 
                                JOptionPane.INFORMATION_MESSAGE);
                        }
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, 
                        "Error: Por favor ingrese un número válido.", 
                        "Error de Formato", 
                        JOptionPane.ERROR_MESSAGE);
                }
            } else {
                // Opción Salir o cerrar ventana
                continuar = false;
                JOptionPane.showMessageDialog(null, "Cerrando el sistema...");
            }
        }
    }
}
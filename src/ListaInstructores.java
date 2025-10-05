import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableModel;

public class ListaInstructores {
    private JPanel lista_instructores;
    private JButton agregarButton;
    private JPanel botones_instructores;
    private JPanel tabla_instructores;
    private JTable tabla_datos;

    public ListaInstructores() {


        TableModel datamodel = new AbstractTableModel() {
            @Override // determinar el numero de filas
            public int getRowCount() {
                return 3;
            }

            @Override //determinar columnas
            public int getColumnCount() {
                return 3;
            }
            public String getColumname(int column){
                String nombre=null;
                switch(column){
                    case 1:nombre="RFC";
                        break;
                    case 2:nombre="CURP";
                        break;
                    case 3:nombre="Nombre";
                        break;

                }
                return nombre;
            }
            @Override
            public Object getValueAt(int rowIndex, int columnIndex) {
                return null;
            }
        };
    }
    public JPanel getLista_instructores() {
        return null;
    }
    public JPanel getBotones_instructores() {
        return botones_instructores;

    }
    public JPanel getPanel() {
        return lista_instructores;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("ListaInstructores");
        ListaInstructores listaInstructores = new ListaInstructores();
        frame.setContentPane(listaInstructores.getLista_instructores()); // Usar getLista_instructores si es el panel principal
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
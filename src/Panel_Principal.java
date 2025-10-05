import javax.swing.*;
import java.awt.*;

public class Panel_Principal {
    private JPanel panelPrincipal;  // Panel principal
    private JPanel panelMenu;       // Panel lateral con botones
    private JPanel panelCentral;    // Panel con CardLayout
    private JPanel panel1, panel2, panel3; // Subpaneles

    public Panel_Principal() {
        // Crear panel principal
        panelPrincipal = new JPanel(new BorderLayout());

        // Panel de menú con botones
        panelMenu = new JPanel(new GridLayout(3, 1, 5, 5));
        JButton menu1Button = new JButton("Panel 1");
        JButton menu2Button = new JButton("Panel 2");
        JButton menu3Button = new JButton("Panel 3");
        panelMenu.add(menu1Button);
        panelMenu.add(menu2Button);
        panelMenu.add(menu3Button);

        // Panel central con CardLayout
        panelCentral = new JPanel(new CardLayout());

        // Subpaneles
        panel1 = new JPanel();
        panel1.setBackground(Color.RED);
        panel1.add(new JLabel("Este es el Panel 1"));

        panel2 = new JPanel();
        panel2.setBackground(Color.GREEN);
        panel2.add(new JLabel("Este es el Panel 2"));

        panel3 = new JPanel();
        panel3.setBackground(Color.BLUE);
        panel3.add(new JLabel("Este es el Panel 3"));

        // Agregar subpaneles al CardLayout
        panelCentral.add(panel1, "panel1");
        panelCentral.add(panel2, "panel2");
        panelCentral.add(panel3, "panel3");
q
        // Agregar paneles al panel principal
        panelPrincipal.add(panelMenu, BorderLayout.WEST);
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        // Configurar botones para mostrar los paneles
        CardLayout cardLayout = (CardLayout) panelCentral.getLayout();
        menu1Button.addActionListener(e -> cardLayout.show(panelCentral, "panel1"));
        menu2Button.addActionListener(e -> cardLayout.show(panelCentral, "panel2"));
        menu3Button.addActionListener(e -> cardLayout.show(panelCentral, "panel3"));
    }

    public JPanel getPanelPrincipal() {
        return panelPrincipal;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Cambiar Look and Feel al del sistema operativo
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

                JFrame frame = new JFrame("Sistema Principal");
                Panel_Principal principal = new Panel_Principal();

                frame.setContentPane(principal.getPanelPrincipal());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(800, 600);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

}

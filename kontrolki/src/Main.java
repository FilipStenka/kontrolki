import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

 class kontrolki extends JFrame {

    private JTextField poleWieku;
    private JCheckBox regulamin;
    private JButton zatwierdz;

    public kontrolki() {
        super("Formularz");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setSize(300, 150);


        poleWieku = new JTextField(10);
        regulamin = new JCheckBox("Akceptuję regulamin");
        zatwierdz = new JButton("Zatwierdź");


        zatwierdz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int wiek = Integer.parseInt(poleWieku.getText());
                    boolean regulaminZaznaczony = regulamin.isSelected();

                    if (wiek >= 18 && regulaminZaznaczony) {
                        JOptionPane.showMessageDialog(null, "rejestracja powiodła się");
                    } else {
                        JOptionPane.showMessageDialog(null, "wymagany wiek 18+ i akceptacja regulaminu");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "podaj prawidłowy wiek");
                }
            }
        });


        this.add(new JLabel("Wiek:"));
        this.add(poleWieku);
        this.add(regulamin);
        this.add(zatwierdz);

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(kontrolki::new);
    }
}

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Launcher extends JFrame {
    public Launcher() {
        setTitle("Employee Record Management System");
        setSize(560, 390);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));

        JLabel title = new JLabel("EMPLOYEE RECORD MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        root.add(title, BorderLayout.NORTH);

        JPanel phases = new JPanel(new GridLayout(4, 1, 10, 10));
        addPhaseButton(phases, "PHASE 1  -  Employee Records, Linked List, Stack & Queue",
                "phase1", "EmployeeRecordManagementSystem");
        addPhaseButton(phases, "PHASE 2  -  Advanced Data Structures",
                "phase2", "EmployeeRecordManagementPhase2");
        addPhaseButton(phases, "PHASE 3  -  Employee Management & Algorithms",
                "phase3", "EmployeeRecordManagementPhase3");
        addPhaseButton(phases, "PHASE 4  -  Advanced Algorithms & Budget Tools",
                "phase4", "EmployeeRecordManagementPhase4");
        root.add(phases, BorderLayout.CENTER);

        JLabel note = new JLabel("Choose a phase to open its application.", SwingConstants.CENTER);
        root.add(note, BorderLayout.SOUTH);
        setContentPane(root);
    }

    private void addPhaseButton(JPanel panel, String label, String folder, String className) {
        JButton button = new JButton(label);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.addActionListener(e -> launch(folder, className));
        panel.add(button);
    }

    private void launch(String folder, String className) {
        try {
            String java = System.getProperty("java.home") + File.separator + "bin"
                    + File.separator + (System.getProperty("os.name").toLowerCase().contains("win")
                    ? "java.exe" : "java");
            File classpath = new File("build" + File.separator + folder);
            new ProcessBuilder(java, "-cp", classpath.getPath(), className)
                    .directory(new File(".")).start();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not launch " + folder + ". Run build.bat first.\n" + ex.getMessage(),
                    "Launch error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Launcher().setVisible(true));
    }
}

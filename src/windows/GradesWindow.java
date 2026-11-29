// Ref: P2-7B-ORION
package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import ui.components.MyButton;
import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {
    private MyTable table;
    private MyTextField subjectField;
    private MyTextField gradeField;
    private JLabel averageLabel;

    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(560, 620));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);

        // mock data
        String[] columns = { "Subject", "Grade" };
        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };
        table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        // Panel inferior con formulario y botones
        MyPanel bottomPanel = new MyPanel(baseTheme, 10, new GridLayout(2, 1, 0, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        // Fila 1: Campos de texto y botón Agregar
        MyPanel formRow = new MyPanel(baseTheme, 0, new FlowLayout(FlowLayout.LEFT, 12, 5));
        formRow.setBorderColor(null);

        subjectField = new MyTextField("Materia", baseTheme);
        subjectField.setPreferredSize(new Dimension(220, 38));

        gradeField = new MyTextField("Nota (0-100)", baseTheme);
        gradeField.setPreferredSize(new Dimension(130, 38));

        MyButton addButton = new MyButton("Agregar", baseTheme, 8);
        addButton.setPreferredSize(new Dimension(120, 38));

        formRow.add(subjectField);
        formRow.add(gradeField);
        formRow.add(addButton);

        // Fila 2: Botones Borrar, Promedio y etiqueta de resultado
        MyPanel actionsRow = new MyPanel(baseTheme, 0, new FlowLayout(FlowLayout.LEFT, 12, 5));
        actionsRow.setBorderColor(null);

        MyButton deleteButton = new MyButton("Borrar", baseTheme, 8);
        deleteButton.setPreferredSize(new Dimension(120, 38));

        MyButton averageButton = new MyButton("Promedio", baseTheme, 8);
        averageButton.setPreferredSize(new Dimension(120, 38));

        averageLabel = new JLabel();
        averageLabel.setFont(baseTheme.font(Font.BOLD, 16));
        averageLabel.setForeground(baseTheme.surface());
        averageLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));

        actionsRow.add(deleteButton);
        actionsRow.add(averageButton);
        actionsRow.add(averageLabel);

        bottomPanel.add(formRow);
        bottomPanel.add(actionsRow);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Eventos
        addButton.addActionListener(e -> handleAddGrade());
        deleteButton.addActionListener(e -> handleDeleteGrade());
        averageButton.addActionListener(e -> updateAverageDisplay());

        // Mostrar promedio inicial automáticamente
        updateAverageDisplay();

        setVisible(true);
    }

    private void handleAddGrade() {
        String subject = subjectField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (subject.isEmpty()) {
            JOptionPane.showMessageDialog(this, "La materia no puede estar vacía.", "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int grade;
        try {
            grade = Integer.parseInt(gradeText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La nota debe ser un número entero válido.", "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (grade < 0 || grade > 100) {
            JOptionPane.showMessageDialog(this, "La nota debe estar entre 0 y 100.", "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        table.addRow(new Object[] { subject, grade });
        subjectField.setText("");
        gradeField.setText("");
        subjectField.requestFocus();

        // Punto extra: actualiza promedio automáticamente al agregar
        updateAverageDisplay();
    }

    private void handleDeleteGrade() {
        boolean deleted = table.removeSelectedRow();
        if (!deleted) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila de la tabla para borrar.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Punto extra: actualiza promedio automáticamente al borrar
        updateAverageDisplay();
    }

    private void updateAverageDisplay() {
        if (table.getRowCount() == 0) {
            averageLabel.setText("Promedio (7B): No hay notas");
            return;
        }
        double avg = table.getAverage();
        averageLabel.setText(String.format("Promedio (7B): %.2f", avg));
    }
}
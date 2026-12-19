package HospitalSystem;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HospitalSystemGUI extends JFrame {
    private final Color navy = new Color(17, 32, 57);
    private final Color blue = new Color(27, 86, 220);
    private final Color ice = new Color(242, 246, 251);

    private final ArrayList<Patient> patients = new ArrayList<>();
    private final PatientManager manager = new PatientManager();
    private final String[] columns = {"Patient ID", "Patient name", "Room", "Diagnosis", "Severity", "Admitted"};
    private final DefaultTableModel rows = new DefaultTableModel(columns, 0);
    private final JTable table = new JTable(rows);
    private final JLabel count = new JLabel();
    private final JLabel message = new JLabel();
    private final String[] searchTypes = {"Patient ID", "Patient name", "Room", "Diagnosis", "Severity", "Admission date"};
    private final JComboBox<String> searchType = new JComboBox<>(searchTypes);

    public HospitalSystemGUI() {
        super("PulseDesk | Patient register");
        setIconImage(new ImageIcon(getClass().getResource("pulsedesk.png")).getImage());
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                try {
                    savePatients();
                    dispose();
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(HospitalSystemGUI.this, "Could not save patients: " + ex.getMessage());
                }
            }
        });
        setSize(1000, 620);
        setMinimumSize(new Dimension(710, 460));
        setLocationRelativeTo(null);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(BorderFactory.createEmptyBorder(15, 24, 15, 24));
        JLabel brand = new JLabel("+   PulseDesk");
        brand.setFont(new Font("SansSerif", Font.BOLD, 24));
        brand.setForeground(Color.WHITE);
        count.setForeground(Color.WHITE);
        header.add(brand, BorderLayout.WEST);
        header.add(count, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(0, 12));
        body.setBackground(ice);
        body.setBorder(BorderFactory.createEmptyBorder(20, 24, 16, 24));
        add(body, BorderLayout.CENTER);

        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setOpaque(false);
        JLabel title = new JLabel("Patient register");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(navy);
        titleBar.add(title, BorderLayout.WEST);
        JButton admit = makeButton("+  Admit patient", blue);
        titleBar.add(admit, BorderLayout.EAST);

        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        searchBar.setOpaque(false);
        searchBar.add(new JLabel("Search by"));
        searchBar.add(searchType);
        JButton search = makeButton("Search", blue);
        JButton reset = makeButton("Show all", Color.WHITE);
        searchBar.add(search);
        searchBar.add(reset);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        top.setOpaque(false);
        top.add(titleBar, BorderLayout.NORTH);
        top.add(searchBar, BorderLayout.SOUTH);
        body.add(top, BorderLayout.NORTH);

        table.setDefaultEditor(Object.class, null); // Edits go through the manager.
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        table.setRowHeight(36);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setShowVerticalLines(false);
        table.setGridColor(ice);
        table.setSelectionBackground(new Color(216, 231, 255));
        table.setSelectionForeground(navy);
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        body.add(scroll, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.setOpaque(false);
        JButton view = makeButton("View record", Color.WHITE);
        JButton edit = makeButton("Edit details", Color.WHITE);
        JButton dismiss = makeButton("Dismiss patient", Color.WHITE);
        buttons.add(view);
        buttons.add(edit);
        buttons.add(dismiss);
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.add(message, BorderLayout.WEST);
        footer.add(buttons, BorderLayout.EAST);
        body.add(footer, BorderLayout.SOUTH);

        admit.addActionListener(e -> admitPatient());
        search.addActionListener(e -> searchPatients());
        reset.addActionListener(e -> showAll());
        view.addActionListener(e -> viewRecord());
        edit.addActionListener(e -> editPatient());
        dismiss.addActionListener(e -> dismissPatient());
        showAll();
    }

    private JButton makeButton(String text, Color background) {
        JButton button = new JButton(text);
        button.setBackground(background);
        button.setForeground(navy);
        if (background.equals(blue)) button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setMargin(new Insets(8, 14, 8, 14));
        return button;
    }

    private void addRow(Patient p) {
        String name = p.getPatientFirstName() + " " + p.getPatientLastName();
        rows.addRow(new Object[]{p.getPatientID(), name, p.getPatientRoomNumber(),
                p.getPatientDiagnosis(), p.getConditionSeverity(), p.getPatientAdmissionDate()});
    }

    private void showAll() {
        rows.setRowCount(0);
        for (Patient p : patients) addRow(p);
        count.setText(patients.size() + " admitted");
        message.setText("All records (" + patients.size() + ")");
        if (patients.isEmpty()) message.setText("Admit a patient to get started.");
    }

    private Patient selectedPatient() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient in the table first.");
            return null;
        }
        String id = table.getValueAt(row, 0).toString();
        return manager.searchByPatientID(patients, id);
    }

    // One label and one input per row in the admission and edit forms.
    private void addField(JPanel form, String label, JComponent input) {
        form.add(new JLabel(label));
        form.add(input);
    }

    private void admitPatient() {
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 6));
        JTextField first = new JTextField(18);
        JTextField last = new JTextField();
        JTextField weight = new JTextField();
        JTextField year = new JTextField();
        String[] types = {"Unknown", "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        JComboBox<String> blood = new JComboBox<>(types);
        JTextField allergies = new JTextField();
        JTextField room = new JTextField();
        JTextField diagnosis = new JTextField();
        JComboBox<ConditionSeverity> severity = new JComboBox<>(ConditionSeverity.values());
        JTextField notes = new JTextField();
        addField(form, "First name", first);
        addField(form, "Last name", last);
        addField(form, "Weight (kg)", weight);
        addField(form, "Birth year", year);
        addField(form, "Blood type", blood);
        addField(form, "Allergies", allergies);
        addField(form, "Room number", room);
        addField(form, "Diagnosis", diagnosis);
        addField(form, "Severity", severity);
        addField(form, "Additional notes", notes);

        while (confirmForm(form, "Admit patient")) {
            if (first.getText().trim().isEmpty() || last.getText().trim().isEmpty()
                    || diagnosis.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter both names and a diagnosis.");
                continue;
            }
            try {
                double kg = Double.parseDouble(weight.getText().trim());
                int birth = Integer.parseInt(year.getText().trim());
                if (!Double.isFinite(kg) || kg <= 0 || birth < 1 || birth > LocalDate.now().getYear()) {
                    JOptionPane.showMessageDialog(this, "Check the weight and birth year.");
                    continue;
                }
                boolean added = manager.admitPatient(patients, first.getText().trim(), last.getText().trim(),
                        kg, (String) blood.getSelectedItem(), allergies.getText().trim(), birth,
                        diagnosis.getText().trim(), (ConditionSeverity) severity.getSelectedItem());
                if (added) {
                    Patient p = patients.get(patients.size() - 1);
                    p.setPatientRoomNumber(room.getText().trim());
                    p.setAdditionalNotes(notes.getText().trim());
                    showAll();
                }
                return;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Use a number for weight and a whole number for birth year.");
            }
        }
    }

    private boolean confirmForm(JPanel form, String title) {
        int choice = JOptionPane.showConfirmDialog(this, form, title,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        return choice == JOptionPane.OK_OPTION;
    }

    private void editPatient() {
        Patient p = selectedPatient();
        if (p == null) return;
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 6));
        JTextField diagnosis = new JTextField(p.getPatientDiagnosis(), 18);
        JComboBox<ConditionSeverity> severity = new JComboBox<>(ConditionSeverity.values());
        severity.setSelectedItem(p.getConditionSeverity());
        JTextField notes = new JTextField(p.getAdditionalNotes());
        addField(form, "Diagnosis", diagnosis);
        addField(form, "Severity", severity);
        addField(form, "Additional notes", notes);
        while (confirmForm(form, "Edit patient " + p.getPatientID())) {
            if (diagnosis.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a diagnosis.");
                continue;
            }
            manager.editPatientDetails(patients, p.getPatientID(), diagnosis.getText().trim(),
                    (ConditionSeverity) severity.getSelectedItem(), notes.getText().trim());
            showAll();
            return;
        }
    }

    private void dismissPatient() {
        Patient p = selectedPatient();
        if (p == null) return;
        int choice = JOptionPane.showConfirmDialog(this,
                "Dismiss " + p.getPatientFirstName() + " " + p.getPatientLastName() + " (" + p.getPatientID() + ")?",
                "Dismiss patient", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            manager.dismissPatient(patients, p.getPatientID());
            showAll();
        }
    }

    private void viewRecord() {
        Patient p = selectedPatient();
        if (p == null) return;
        JTextArea record = new JTextArea(15, 30);
        record.setEditable(false);
        record.setLineWrap(true);
        record.setWrapStyleWord(true);
        record.setMargin(new Insets(12, 12, 12, 12));
        record.setFont(new Font("SansSerif", Font.PLAIN, 15));
        record.append("Patient ID: " + p.getPatientID() + "\n");
        record.append("Admitted: " + p.getPatientAdmissionDate() + "\n");
        record.append("Room: " + p.getPatientRoomNumber() + "\n");
        record.append("Birth year: " + p.getPatientBirthYear() + "\n");
        record.append("Age: " + p.getPatientAge() + "\n");
        record.append("Weight: " + p.getPatientWeight() + " kg\n\n");
        record.append("Blood type: " + p.getPatientBloodType() + "\n");
        record.append("Allergies: " + p.getPatientAllergies() + "\n");
        record.append("Diagnosis: " + p.getPatientDiagnosis() + "\n");
        record.append("Severity: " + p.getConditionSeverity() + "\n");
        record.append("Notes: " + p.getAdditionalNotes());
        record.setCaretPosition(0);
        JOptionPane.showMessageDialog(this, new JScrollPane(record),
                p.getPatientFirstName() + " " + p.getPatientLastName(), JOptionPane.PLAIN_MESSAGE);
    }

    private void searchPatients() {
        String type = (String) searchType.getSelectedItem();
        Patient[] matches;
        if ("Severity".equals(type)) {
            JComboBox<ConditionSeverity> severity = new JComboBox<>(ConditionSeverity.values());
            JPanel form = new JPanel();
            addField(form, "Severity", severity);
            if (!confirmForm(form, "Search patients")) return;
            matches = manager.searchByConditionSeverity(patients, (ConditionSeverity) severity.getSelectedItem());
        } else {
            String prompt = "Enter " + type.toLowerCase() + ":";
            if ("Patient name".equals(type)) prompt = "Enter first name:";
            if ("Admission date".equals(type)) prompt = "Enter admission date (d/m/yyyy):";
            String value = JOptionPane.showInputDialog(this, prompt);
            if (value == null) return;
            value = value.trim();
            switch (type) {
                case "Patient ID":
                    Patient found = manager.searchByPatientID(patients, value.toUpperCase(java.util.Locale.ROOT));
                    matches = new Patient[]{found};
                    break;
                case "Patient name":
                    String last = JOptionPane.showInputDialog(this, "Enter last name:");
                    if (last == null) return;
                    matches = manager.searchByPatientName(patients, value, last.trim());
                    break;
                case "Room":
                    matches = manager.searchByPatientRoomNumber(patients, value);
                    break;
                case "Diagnosis":
                    matches = manager.searchByPatientDiagnosis(patients, value);
                    break;
                default:
                    matches = manager.searchByAdmissionDate(patients, value);
            }
        }

        rows.setRowCount(0);
        for (Patient p : matches) {
            // The manager's results array can have empty slots.
            if (p != null) addRow(p);
        }
        message.setText("Matching records: " + rows.getRowCount());
    }

    // Each patient occupies 12 lines, written and read in the same order.
    // The form uses single-line text fields, so blank lines can represent empty fields.
    private final Path saveFile = Paths.get("patients.txt");

    private void savePatients() throws IOException {
        Path temp = Files.createTempFile(saveFile.toAbsolutePath().getParent(), "patients-", ".tmp");
        try {
            try (BufferedWriter out = Files.newBufferedWriter(temp)) {
                writeLine(out, Patient.totalPatients);
                writeLine(out, Patient.registeredPatientIDs.size());
                for (String id : Patient.registeredPatientIDs) writeLine(out, id);
                writeLine(out, patients.size());
                for (Patient p : patients) {
                    writeLine(out, p.getPatientID());
                    writeLine(out, p.getPatientFirstName());
                    writeLine(out, p.getPatientLastName());
                    writeLine(out, p.getPatientBirthYear());
                    writeLine(out, p.getPatientWeight());
                    writeLine(out, p.getPatientBloodType());
                    writeLine(out, p.getPatientAllergies());
                    writeLine(out, p.getPatientDiagnosis());
                    writeLine(out, p.getConditionSeverity());
                    writeLine(out, p.getPatientAdmissionDate());
                    writeLine(out, p.getPatientRoomNumber());
                    writeLine(out, p.getAdditionalNotes());
                }
            }
            Files.move(temp, saveFile, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private void writeLine(BufferedWriter out, Object value) throws IOException {
        if (value != null) out.write(value.toString());
        out.newLine();
    }

    private String readLine(BufferedReader in) throws IOException {
        String value = in.readLine();
        if (value == null) throw new IOException("The patient file ended early.");
        return value;
    }

    private void loadPatients() throws IOException {
        if (Files.notExists(saveFile)) return; // First launch
        try (BufferedReader in = Files.newBufferedReader(saveFile)) {
            int total = Integer.parseInt(readLine(in));
            int idCount = Integer.parseInt(readLine(in));
            ArrayList<String> ids = new ArrayList<>();
            for (int i = 0; i < idCount; i++) ids.add(readLine(in));
            int count = Integer.parseInt(readLine(in));
            ArrayList<Patient> loaded = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                Patient p = new Patient(); // Restore the original ID and admission date.
                p.setPatientID(readLine(in));
                p.setPatientFirstName(readLine(in));
                p.setPatientLastName(readLine(in));
                p.setPatientBirthYear(Integer.parseInt(readLine(in)));
                p.setPatientAge(LocalDate.now().getYear() - p.getPatientBirthYear());
                p.setPatientWeight(Double.parseDouble(readLine(in)));
                p.setPatientBloodType(readLine(in));
                p.setPatientAllergies(readLine(in));
                p.setPatientCondition(readLine(in));
                p.setConditionSeverity(ConditionSeverity.valueOf(readLine(in)));
                p.setPatientAdmissionDate(readLine(in));
                p.setPatientRoomNumber(readLine(in));
                p.setAdditionalNotes(readLine(in));
                loaded.add(p);
            }
            if (count < 0 || count > idCount || total != idCount || in.readLine() != null)
                throw new IOException("The patient file has unexpected contents.");
            patients.addAll(loaded);
            Patient.registeredPatientIDs = ids;
            Patient.totalPatients = total;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HospitalSystemGUI window = new HospitalSystemGUI();
            try {
                window.loadPatients();
                window.showAll();
                window.setVisible(true);
            } catch (IOException | IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, "Could not open patients.txt: " + ex.getMessage());
                window.dispose();
            }
        });
    }
}

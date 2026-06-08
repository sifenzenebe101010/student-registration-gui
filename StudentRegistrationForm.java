import javax.swing.*;
import java.awt.*;
import java.util.Date;
import java.util.Calendar;

public class StudentRegistrationForm extends JFrame {

    private JTextField txtFullName, txtID, txtEmail, txtPhone, txtOtherSkill;
    private JPasswordField txtPassword;
    private JRadioButton rbMale, rbFemale;
    private JComboBox<String> cbDepartment;
    private JCheckBox chkJava, chkCpp, chkPython, chkJs, chkOther;
    private JCheckBox chkDS, chkOOP, chkDB, chkOS, chkWeb;
    private JTextArea txtAddress;
    private JSpinner dateSpinner;

    public StudentRegistrationForm() {

        setTitle("Student Registration Form");
        setSize(900, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(235, 242, 250));

        JLabel lblHeader = new JLabel("Student Registration Form", JLabel.CENTER);
        lblHeader.setFont(new Font("Arial", Font.BOLD, 22));
        lblHeader.setOpaque(true);
        lblHeader.setBackground(new Color(190, 210, 240));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(lblHeader, BorderLayout.NORTH);

        JPanel container = new JPanel(new GridLayout(2, 2, 10, 10));
        container.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Personal Information
        JPanel pnlPersonal = new JPanel(new GridLayout(7, 2, 5, 5));
        pnlPersonal.setBorder(BorderFactory.createTitledBorder("Personal Information"));

        txtFullName = new JTextField();
        txtID = new JTextField();
        txtPassword = new JPasswordField();
        txtEmail = new JTextField();
        txtPhone = new JTextField();

        rbMale = new JRadioButton("Male", true);
        rbFemale = new JRadioButton("Female");

        ButtonGroup bgGender = new ButtonGroup();
        bgGender.add(rbMale);
        bgGender.add(rbFemale);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);

        SpinnerDateModel model =
                new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);

        dateSpinner = new JSpinner(model);
        JSpinner.DateEditor editor =
                new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy");
        dateSpinner.setEditor(editor);

        pnlPersonal.add(new JLabel("Full Name:"));
        pnlPersonal.add(txtFullName);

        pnlPersonal.add(new JLabel("Student ID:"));
        pnlPersonal.add(txtID);

        pnlPersonal.add(new JLabel("Password:"));
        pnlPersonal.add(txtPassword);

        pnlPersonal.add(new JLabel("Gender:"));
        pnlPersonal.add(genderPanel);

        pnlPersonal.add(new JLabel("Date of Birth:"));
        pnlPersonal.add(dateSpinner);

        pnlPersonal.add(new JLabel("Email:"));
        pnlPersonal.add(txtEmail);

        pnlPersonal.add(new JLabel("Phone:"));
        pnlPersonal.add(txtPhone);

        // Department
        JPanel pnlDept = new JPanel();
        pnlDept.setBorder(BorderFactory.createTitledBorder("Department"));

        cbDepartment = new JComboBox<>(new String[]{
                "Computer Science",
                "Software Engineering",
                "Information Technology"
        });

        pnlDept.add(cbDepartment);

        // Skills
        JPanel pnlSkills = new JPanel(new GridLayout(6, 1));
        pnlSkills.setBorder(BorderFactory.createTitledBorder("Programming Skills"));

        chkJava = new JCheckBox("Java");
        chkCpp = new JCheckBox("C++");
        chkPython = new JCheckBox("Python");
        chkJs = new JCheckBox("JavaScript");
        chkOther = new JCheckBox("Other");

        txtOtherSkill = new JTextField();

        pnlSkills.add(chkJava);
        pnlSkills.add(chkCpp);
        pnlSkills.add(chkPython);
        pnlSkills.add(chkJs);
        pnlSkills.add(chkOther);
        pnlSkills.add(txtOtherSkill);

        JPanel pnlRight = new JPanel(new GridLayout(2, 1, 5, 5));
        pnlRight.add(pnlDept);
        pnlRight.add(pnlSkills);

        // Courses
        JPanel pnlCourses = new JPanel(new GridLayout(5, 1));
        pnlCourses.setBorder(BorderFactory.createTitledBorder("Course Selection"));

        chkDS = new JCheckBox("Data Structures");
        chkOOP = new JCheckBox("Object Oriented Programming");
        chkDB = new JCheckBox("Database Systems");
        chkOS = new JCheckBox("Operating Systems");
        chkWeb = new JCheckBox("Web Development");

        pnlCourses.add(chkDS);
        pnlCourses.add(chkOOP);
        pnlCourses.add(chkDB);
        pnlCourses.add(chkOS);
        pnlCourses.add(chkWeb);

        // Address
        JPanel pnlAddress = new JPanel(new BorderLayout());
        pnlAddress.setBorder(BorderFactory.createTitledBorder("Address"));

        txtAddress = new JTextArea(5, 20);
        pnlAddress.add(new JScrollPane(txtAddress), BorderLayout.CENTER);

        container.add(pnlPersonal);
        container.add(pnlRight);
        container.add(pnlCourses);
        container.add(pnlAddress);

        add(container, BorderLayout.CENTER);

        // Buttons
        JPanel pnlButtons = new JPanel();

        JButton btnSubmit = new JButton("Submit");
        JButton btnClear = new JButton("Clear");
        JButton btnExit = new JButton("Exit");

        btnSubmit.setBackground(new Color(70, 130, 220));
        btnSubmit.setForeground(Color.WHITE);

        btnClear.setBackground(Color.ORANGE);

        btnExit.setBackground(Color.RED);
        btnExit.setForeground(Color.WHITE);

        pnlButtons.add(btnSubmit);
        pnlButtons.add(btnClear);
        pnlButtons.add(btnExit);

        add(pnlButtons, BorderLayout.SOUTH);

        // Submit Action
        btnSubmit.addActionListener(e -> {

            String gender = rbMale.isSelected() ? "Male" : "Female";

            String data =
                    "Name: " + txtFullName.getText() +
                    "\nID: " + txtID.getText() +
                    "\nGender: " + gender +
                    "\nDepartment: " + cbDepartment.getSelectedItem();

            JOptionPane.showMessageDialog(
                    this,
                    data,
                    "Registration Submitted",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Clear Action
        btnClear.addActionListener(e -> {

            txtFullName.setText("");
            txtID.setText("");
            txtPassword.setText("");
            txtEmail.setText("");
            txtPhone.setText("");
            txtAddress.setText("");
            txtOtherSkill.setText("");

            chkJava.setSelected(false);
            chkCpp.setSelected(false);
            chkPython.setSelected(false);
            chkJs.setSelected(false);
            chkOther.setSelected(false);

            chkDS.setSelected(false);
            chkOOP.setSelected(false);
            chkDB.setSelected(false);
            chkOS.setSelected(false);
            chkWeb.setSelected(false);

            rbMale.setSelected(true);
            dateSpinner.setValue(new Date());
        });

        // Exit Action
        btnExit.addActionListener(e -> System.exit(0));

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentRegistrationForm::new);
    }
}
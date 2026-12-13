package kz.cinema.view;

import kz.cinema.controller.CinemaController;
import kz.cinema.model.User;
import kz.cinema.util.I18n;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.Dimension;
import java.awt.GridBagLayout;

public class LoginFrame extends JFrame {
    private final CinemaController controller = new CinemaController();

    public LoginFrame() {
        super("CINÉMA | Вход");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(460, 620);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Ui.BG);

        JPanel root = new JPanel(new GridBagLayout());
        root.setOpaque(false);
        JPanel card = new JPanel();
        card.setBackground(Ui.PANEL);
        card.setBorder(new EmptyBorder(28, 38, 32, 38));
        card.setLayout(new javax.swing.BoxLayout(card, javax.swing.BoxLayout.Y_AXIS));

        JComboBox<I18n.Language> language = new JComboBox<>(I18n.Language.values());
        language.setSelectedItem(I18n.language());
        language.setMaximumSize(new Dimension(360, 36));
        language.setAlignmentX(.5f);
        language.addActionListener(event -> {
            I18n.setLanguage((I18n.Language) language.getSelectedItem());
            new LoginFrame().setVisible(true);
            dispose();
        });
        card.add(language);
        card.add(javax.swing.Box.createVerticalStrut(18));

        JLabel logo = Ui.label("CINÉMA", 34, true);
        logo.setForeground(Ui.ACCENT);
        logo.setAlignmentX(.5f);
        card.add(logo);
        JLabel subtitle = Ui.label("Кино. Билеты. Впечатления.", 14, false);
        subtitle.setForeground(Ui.MUTED);
        subtitle.setAlignmentX(.5f);
        card.add(javax.swing.Box.createVerticalStrut(8));
        card.add(subtitle);
        card.add(javax.swing.Box.createVerticalStrut(30));
        card.add(Ui.label("Вход в систему", 21, true));
        card.add(javax.swing.Box.createVerticalStrut(18));

        JTextField username = new JTextField("admin");
        JPasswordField password = new JPasswordField("admin123");
        Ui.field(username);
        Ui.field(password);
        username.setMaximumSize(new Dimension(360, 42));
        password.setMaximumSize(new Dimension(360, 42));
        card.add(Ui.label("ЛОГИН", 11, true));
        card.add(javax.swing.Box.createVerticalStrut(6));
        card.add(username);
        card.add(javax.swing.Box.createVerticalStrut(14));
        card.add(Ui.label("ПАРОЛЬ", 11, true));
        card.add(javax.swing.Box.createVerticalStrut(6));
        card.add(password);
        card.add(javax.swing.Box.createVerticalStrut(22));

        JButton login = Ui.button("Войти  →", true);
        login.setAlignmentX(.5f);
        login.addActionListener(event -> {
            var authenticated = controller.auth().login(username.getText(), new String(password.getPassword()));
            if (authenticated.isEmpty()) {
                Ui.toast(this, "Неверный логин или пароль.");
                return;
            }
            new MainFrame(controller, authenticated.get()).setVisible(true);
            dispose();
        });
        card.add(login);
        card.add(javax.swing.Box.createVerticalStrut(18));
        JLabel hint = Ui.label("Демо: admin / admin123   ·   cashier / cashier123", 11, false);
        hint.setForeground(Ui.MUTED);
        hint.setAlignmentX(.5f);
        card.add(hint);
        root.add(card);
        add(root);
        getRootPane().setDefaultButton(login);
    }
}

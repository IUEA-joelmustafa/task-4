import javax.swing.*;
import java.awt.*;

public class SwingMultiPanelApp {
    JFrame borderFrame;
    JPanel mainPanel;
    CardLayout cardLayout;

    public SwingMultiPanelApp() {
        createBorderFrame();
    }

    public JFrame createBorderFrame() {
        borderFrame = new JFrame();
        MultiPanels multiP = new MultiPanels();

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        JPanel homePanel = multiP.createHomePanel();
        JPanel settingPanel = multiP.createSettingPanel();
        JPanel aboutPanel = multiP.createAboutPanel();

        mainPanel.add(homePanel,"HOME");
        mainPanel.add(settingPanel,"SETTING");
        mainPanel.add(aboutPanel,"ABOUT");

        borderFrame.add(mainPanel);
        borderFrame.setJMenuBar(createJMenuBar());

        borderFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        borderFrame.setSize(600,400);
        borderFrame.setVisible(true);

        return borderFrame;
    }

    public JMenuBar createJMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");

        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu viewMenu = new JMenu("View");
        JMenuItem homeItem = new JMenuItem("Home");
        JMenuItem settingItem = new JMenuItem("Setting");
        JMenuItem aboutItem = new JMenuItem("About");

        homeItem.addActionListener(e -> cardLayout.show(mainPanel,"HOME"));
        settingItem.addActionListener(e -> cardLayout.show(mainPanel,"SETTING"));
        aboutItem.addActionListener(e -> cardLayout.show(mainPanel,"ABOUT"));

        viewMenu.add(homeItem);
        viewMenu.add(settingItem);
        viewMenu.add(aboutItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem infoItem = new JMenuItem("Info");
        infoItem.addActionListener(e -> JOptionPane.showMessageDialog(borderFrame,"Working with Menus and Panels"));
        helpMenu.add(infoItem);

        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);

        return  menuBar;
    }
}

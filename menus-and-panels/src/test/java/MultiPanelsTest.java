import org.junit.jupiter.api.Test;
import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class MultiPanelsTest {

    @Test
    void testCreateHomePanel() {
        MultiPanels multiPanels = new MultiPanels();
        JPanel homePanel = multiPanels.createHomePanel();

        assertNotNull(homePanel, "Home panel should not be null");
        assertTrue(homePanel.getLayout() instanceof BorderLayout, "Home panel should use BorderLayout");
        assertEquals(Color.LIGHT_GRAY, homePanel.getBackground(), "Home panel background should be LIGHT_GRAY");

        Component[] components = homePanel.getComponents();
        assertEquals(1, components.length, "Home panel should have exactly 1 component");
        assertTrue(components[0] instanceof JLabel, "The component should be a JLabel");
        JLabel label = (JLabel) components[0];
        assertEquals("WELCOME THIS IS THE HOMEPAGE", label.getText(), "Label text does not match");
    }

    @Test
    void testCreateSettingPanel() {
        MultiPanels multiPanels = new MultiPanels();
        JPanel settingPanel = multiPanels.createSettingPanel();

        assertNotNull(settingPanel, "Setting panel should not be null");
        assertTrue(settingPanel.getLayout() instanceof GridLayout, "Setting panel should use GridLayout");
        GridLayout layout = (GridLayout) settingPanel.getLayout();
        assertEquals(3, layout.getRows(), "GridLayout should have 3 rows");
        assertEquals(2, layout.getColumns(), "GridLayout should have 2 columns");

        Component[] components = settingPanel.getComponents();
        assertEquals(6, components.length, "Setting panel should have 6 components (labels, textfields, checkboxes)");
    }

    @Test
    void testCreateAboutPanel() {
        MultiPanels multiPanels = new MultiPanels();
        JPanel aboutPanel = multiPanels.createAboutPanel();

        assertNotNull(aboutPanel, "About panel should not be null");
        assertEquals(Color.WHITE, aboutPanel.getBackground(), "About panel background should be WHITE");

        Component[] components = aboutPanel.getComponents();
        assertEquals(1, components.length, "About panel should have exactly 1 component");
        assertTrue(components[0] instanceof JTextArea, "The component should be a JTextArea");
        JTextArea textArea = (JTextArea) components[0];
        assertFalse(textArea.isEditable(), "JTextArea in About panel should not be editable");
    }
}

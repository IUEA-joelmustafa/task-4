
import org.junit.jupiter.api.Test;
import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class SwingMultiPanelAppTest {

    // Ensure running GUI tests in headless mode doesn't crash on restrictive CI/CD
    // NOTE: setting java.awt.headless to "true" prevents instantiation of top-level
    // frames like JFrame.
    // If you need a headless environment, you cannot test JFrame creation directly.

    @Test
    void testCreateBorderFrame() {
        SwingMultiPanelApp app = new SwingMultiPanelApp();
        JFrame frame = app.borderFrame; // Note: accessing package-private fields is acceptable in this scope

        assertNotNull(frame, "Frame should be initialized");
        assertEquals(600, frame.getSize().width, "Frame width should be 600");
        assertEquals(400, frame.getSize().height, "Frame height should be 400");
        assertEquals(WindowConstants.EXIT_ON_CLOSE, frame.getDefaultCloseOperation(),
                "Default close operation should be EXIT_ON_CLOSE");

        assertNotNull(frame.getJMenuBar(), "Frame should have a JMenuBar");
        JMenuBar menuBar = frame.getJMenuBar();
        assertEquals(3, menuBar.getMenuCount(), "Menu bar should have exactly 3 menus");

        // Verify the main panel and layout
        assertNotNull(app.mainPanel, "Main panel should be initialized");
        assertTrue(app.mainPanel.getLayout() instanceof CardLayout, "Main panel should use CardLayout");

        // Ensure components are added to the layout (HOME, SETTING, ABOUT)
        Component[] components = app.mainPanel.getComponents();
        assertEquals(3, components.length, "Main panel should contain exactly 3 sub-panels");
    }
}

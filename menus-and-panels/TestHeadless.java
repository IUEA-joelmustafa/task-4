import javax.swing.JFrame;

public class TestHeadless {
    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "true");
        try {
            JFrame frame = new JFrame();
            System.out.println("Frame created! Size: " + frame.getSize());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

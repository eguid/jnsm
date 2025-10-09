package cc.eguid.tools;

import javax.swing.*;

/**
 * 启动入口
 */
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            new NSSMServiceManager().setVisible(true);
        });
    }
}

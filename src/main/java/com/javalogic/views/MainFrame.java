package com.javalogic.views;

import com.javalogic.config.AppConfig;
import com.javalogic.config.Theme;
import com.javalogic.controllers.AppController;
import com.javalogic.models.LessonCategory;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;

/**
 * Jendela utama aplikasi JavaLogic Studio dengan sidebar navigasi dan
 * area konten berbasis CardLayout.
 */
public class MainFrame extends JFrame {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentArea = new JPanel(cardLayout);
    private final SidebarPanel sidebar;
    private final DashboardPanel dashboardPanel;

    public MainFrame(AppController controller) {
        super(AppConfig.APP_NAME + " — " + AppConfig.APP_SUBTITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(AppConfig.DEFAULT_WIDTH, AppConfig.DEFAULT_HEIGHT);
        setMinimumSize(new Dimension(AppConfig.MIN_WIDTH, AppConfig.MIN_HEIGHT));
        setLocationRelativeTo(null);
        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout());

        this.sidebar = new SidebarPanel(this::navigate);
        this.dashboardPanel = new DashboardPanel(controller, this::navigate);

        contentArea.setBackground(Theme.BACKGROUND);
        contentArea.add(dashboardPanel, "dashboard");
        contentArea.add(new LessonPanel(
                LessonCategory.BASIC_JAVA,
                controller.getLessonRepository().getByCategory(LessonCategory.BASIC_JAVA),
                controller.getProgressController()), "basic");
        contentArea.add(new LessonPanel(
                LessonCategory.LOGIC,
                controller.getLessonRepository().getByCategory(LessonCategory.LOGIC),
                controller.getProgressController()), "logic");
        contentArea.add(new LessonPanel(
                LessonCategory.OOP,
                controller.getLessonRepository().getByCategory(LessonCategory.OOP),
                controller.getProgressController()), "oop");
        contentArea.add(new LessonPanel(
                LessonCategory.ALGORITHMS,
                controller.getLessonRepository().getByCategory(LessonCategory.ALGORITHMS),
                controller.getProgressController()), "algo-lessons");
        contentArea.add(new AlgorithmLabPanel(controller.getProgressController()), "algo-lab");
        contentArea.add(new CodeExamplesPanel(
                controller.getCodeExampleRepository().getAll(),
                controller.getProgressController()), "examples");
        contentArea.add(new QuizPanel(controller.getQuizController()), "quiz");

        add(sidebar, BorderLayout.WEST);
        add(contentArea, BorderLayout.CENTER);
    }

    public void navigate(String route) {
        sidebar.setActive(route);
        if ("dashboard".equals(route)) {
            dashboardPanel.refreshStats();
        }
        cardLayout.show(contentArea, route);
    }
}

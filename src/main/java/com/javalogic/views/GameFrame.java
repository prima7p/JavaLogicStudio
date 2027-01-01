package com.javalogic.views;

import com.javalogic.config.AppConfig;
import com.javalogic.config.Theme;
import com.javalogic.controllers.AppController;
import com.javalogic.controllers.GameController;
import com.javalogic.models.MissionLesson;
import com.javalogic.models.World;
import com.javalogic.views.components.XpToastOverlay;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;

/**
 * Jendela utama JavaLogic Studio 2.0 — 2D Pixel-Art Adventure Platform.
 */
public class GameFrame extends JFrame {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentArea = new JPanel(cardLayout);
    private final GameSidebar sidebar;
    private final DashboardView dashboardView;
    private final WorldDetailView worldDetailView;
    private final LessonIdeView lessonIdeView;
    private final XpToastOverlay toastOverlay = new XpToastOverlay();

    public GameFrame(GameController gameController, AppController legacyController) {
        super(AppConfig.APP_NAME + " — " + AppConfig.APP_SUBTITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(AppConfig.DEFAULT_WIDTH, AppConfig.DEFAULT_HEIGHT);
        setMinimumSize(new Dimension(AppConfig.MIN_WIDTH, AppConfig.MIN_HEIGHT));
        setLocationRelativeTo(null);
        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout());

        setGlassPane(toastOverlay);
        gameController.addRewardListener(toastOverlay::showReward);

        this.sidebar = new GameSidebar(gameController, this::navigate);
        this.dashboardView = new DashboardView(gameController, this::navigate, this::openWorld, this::openMission);
        WorldMapView worldMapView = new WorldMapView(gameController, this::openWorld);
        this.worldDetailView = new WorldDetailView(gameController, () -> navigate("worldmap"), this::openMission);
        this.lessonIdeView = new LessonIdeView(gameController, this::openWorld);
        QuestsView questsView = new QuestsView(gameController);
        BadgesView badgesView = new BadgesView(gameController);

        contentArea.setBackground(Theme.BACKGROUND);
        contentArea.add(dashboardView, "dashboard");
        contentArea.add(worldMapView, "worldmap");
        contentArea.add(worldDetailView, "worlddetail");
        contentArea.add(lessonIdeView, "lessonide");
        contentArea.add(questsView, "quests");
        contentArea.add(badgesView, "badges");

        // Classic practice labs seamlessly integrated into the adventure sidebar!
        contentArea.add(new AlgorithmLabPanel(legacyController.getProgressController()), "algo-lab");
        contentArea.add(new CodeExamplesPanel(
                legacyController.getCodeExampleRepository().getAll(),
                legacyController.getProgressController()), "examples");
        contentArea.add(new QuizPanel(legacyController.getQuizController(), gameController), "quiz");

        add(sidebar, BorderLayout.WEST);
        add(contentArea, BorderLayout.CENTER);
    }

    public void navigate(String route) {
        sidebar.setActive(route);
        if ("dashboard".equals(route)) {
            dashboardView.refresh();
        }
        cardLayout.show(contentArea, route);
    }

    public void openWorld(World world) {
        worldDetailView.setWorld(world);
        sidebar.setActive("worldmap");
        cardLayout.show(contentArea, "worlddetail");
    }

    public void openMission(MissionLesson lesson) {
        lessonIdeView.loadMission(lesson);
        sidebar.setActive("worldmap");
        cardLayout.show(contentArea, "lessonide");
    }
}

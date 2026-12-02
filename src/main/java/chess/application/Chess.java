package chess.application;

import chess.display.ChessBoard;
import chess.display.control.ControlPanel;
import chess.intel.Player;
import chess.logic.ChessPosition;
import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Chess extends Application {

    private static ChessGame displayedGame;

    private Group root;
    private HBox layout;
    private static VBox gameView;
    private static ControlPanel controlPanel;
    private Scene scene;

    @Override public void init() {
        System.out.println("Test Init");

        this.root = new Group();

        this.layout = new HBox();
        gameView = new VBox();
        controlPanel = new ControlPanel(0.0);

        this.root.getChildren().add(MouseActions.mouseImageView);

        //this.layout.setAlignment(Pos.TOP_LEFT);
        //this.layout.setFillHeight(false);
        this.layout.getChildren().add(gameView);
        this.layout.getChildren().add(controlPanel.getRoot());
        this.root.getChildren().add(this.layout);

        this.scene = new Scene(root);
    }
    
    @Override public void start(Stage stage) {
        System.out.println("Test Start");
        
        stage.setTitle("Chess Application");
        stage.setScene(this.scene);

        //this.controlPanel.createNewGame(getDefaultAgent(), new Player(true), SinglePawnEndgame.samplePosition(), new ChessBoard(Point2D.ZERO, false, false, new BoardUISettings()), false);
        controlPanel.createNewGame(new Player(), ControlPanel.getDefaultAgent(), new ChessPosition(), new ChessBoard(Point2D.ZERO, false, false, this.controlPanel.configureSettings()), true);

        stage.sizeToScene();
        stage.show();

        // FOR TESTING
        
    }

    public static void loadGame(ChessGame game) {
        System.out.println("Loading game...");
        if (displayedGame != null) {
            //this.displayedGame.forceEnd();
            gameView.getChildren().remove(displayedGame.getBoard().getRoot());
        }
        gameView.getChildren().add(game.getBoard().getRoot());
        controlPanel.adjustHeight(game.getBoard().getBoardSize());
        displayedGame = game;
        System.out.println("Done.");
    }

    public static ChessGame getDisplayedGame() {
        return displayedGame;
    }
}

package chess.display.control;

import java.util.ArrayList;

import chess.application.Chess;
import chess.application.ChessGame;
import chess.display.BoardUISettings;
import chess.display.ChessBoard;
import chess.display.style.Style;
import chess.display.style.StyledButton;
import chess.display.style.StyledText;
import chess.intel.Agent;
import chess.intel.Player;
import chess.intel.strategy.PositionalStrategy;
import chess.intel.strategy.Strategy;
import chess.intel.technique.SinglePawnEndgame;
import chess.intel.technique.SingleQueenEndgame;
import chess.intel.technique.SingleRookEndgame;
import chess.logic.ChessPosition;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

/**
 * Represents a control panel that the user may use to control game options.
 */
public class ControlPanel {

    private static final String[] OPPONENT_TYPE_OPTIONS = {"Human (Hot Seat)", "Computer"};

    private final Group root;
    private final VBox container;
    private final Rectangle backdrop;
    private final VBox choiceBoxContainer;
    private final VBox opponentTypeSelectContainer;
    private final VBox playerColorSelectContainer;
    private final Button newGameButton;
    //private final Button testGameButton;
    private final ChoiceBox<String> opponentTypeSelect;
    private final PlayerColorSelect playerColorSelect;
    private double height;

    public ControlPanel(double height) {
        this.root = new Group();

        this.height = height;
        this.backdrop = new Rectangle(Style.CONTROL_PANEL_WIDTH, this.height - Style.CONTROL_PANEL_BACKDROP_BORDER_THICKNESS, Color.web(Style.CONTROL_PANEL_BACKDROP_COLOR));
        this.backdrop.setStroke(Color.web(Style.CONTROL_PANEL_BACKDROP_BORDER_COLOR));
        this.backdrop.setStrokeWidth(Style.CONTROL_PANEL_BACKDROP_BORDER_THICKNESS);

        this.container = new VBox();
        this.container.setPrefWidth(Style.CONTROL_PANEL_WIDTH);

        this.choiceBoxContainer = new VBox();

        this.opponentTypeSelectContainer = new VBox();
        this.opponentTypeSelectContainer.getChildren().add(new StyledText("Play Against:", Style.DEFAULT_TEXT_STYLE));

        ArrayList<String> opponentTypeOptions = new ArrayList<>();
        for (String option : OPPONENT_TYPE_OPTIONS){
            opponentTypeOptions.add(option);
        }
        this.opponentTypeSelect = new ChoiceBox<>(FXCollections.<String>observableList(opponentTypeOptions));
        this.opponentTypeSelect.setOnAction(e -> onChoiceBoxUpdated());

        this.opponentTypeSelectContainer.getChildren().add(this.opponentTypeSelect);

        this.playerColorSelectContainer = new VBox();
        this.playerColorSelectContainer.getChildren().add(new StyledText("Play As:", Style.DEFAULT_TEXT_STYLE));

        this.playerColorSelect = new PlayerColorSelect();
        this.playerColorSelectContainer.getChildren().add(this.playerColorSelect.getRoot());
        this.playerColorSelectContainer.setPadding(new Insets(Style.CONTROL_PANEL_PCS_TOP_MARGIN, 0, 0, 0));

        this.choiceBoxContainer.getChildren().add(this.opponentTypeSelectContainer);

        this.newGameButton = new StyledButton("New Game", Style.BUTTON_STYLE);
        this.newGameButton.setOnAction(e -> onNewGameButtonPressed());

        this.container.getChildren().add(new StyledText("Configure New Game\n", Style.DEFAULT_TEXT_STYLE));
        this.container.getChildren().add(this.choiceBoxContainer);
        this.container.getChildren().add(new Text(""));
        this.container.getChildren().add(this.newGameButton);
        this.container.setPadding(new Insets(Style.CONTROL_PANEL_TOP_MARGIN, 0, 0, Style.CONTROL_PANEL_LEFT_MARGIN));

        this.root.getChildren().add(this.backdrop);
        this.root.getChildren().add(this.container);
    }

    public Group getRoot(){
        return this.root;
    }

    public void adjustHeight(double height) {
        this.height = height;
        this.backdrop.setHeight(this.height - Style.CONTROL_PANEL_BACKDROP_BORDER_THICKNESS);
    }

    private void onNewGameButtonPressed(){
        System.out.println("Button press read.");
        Player whitePlayer = new Player(true);
        Player blackPlayer = new Player(true);
        boolean flip = true;
        boolean flipAtStart = false;
        if ("Computer".equals(this.opponentTypeSelect.getValue())) {
            boolean userPlaysWhite;
            if ("White".equals(this.playerColorSelect.getValue())) {
                userPlaysWhite = true;
            } else if ("Black".equals(this.playerColorSelect.getValue())) {
                userPlaysWhite = false;
            } else {
                userPlaysWhite = Math.random() > 0.5;
            }

            whitePlayer = userPlaysWhite ? whitePlayer : getDefaultAgent();
            blackPlayer = userPlaysWhite ? getDefaultAgent() : blackPlayer;
            flip = false;
            flipAtStart = !userPlaysWhite;
        }

        Chess.getDisplayedGame().stop();
        
        BoardUISettings settings = configureSettings();
        createNewGame(whitePlayer, blackPlayer, new ChessBoard(Point2D.ZERO, flipAtStart, flip, settings), true);
    }

    private void onChoiceBoxUpdated() {
        if ("Computer".equals(this.opponentTypeSelect.getValue())) {
            if (!this.choiceBoxContainer.getChildren().contains(this.playerColorSelectContainer)) {
                this.choiceBoxContainer.getChildren().add(this.playerColorSelectContainer);
            }
        } else {
            if (this.choiceBoxContainer.getChildren().contains(this.playerColorSelectContainer)) {
                this.choiceBoxContainer.getChildren().remove(this.playerColorSelectContainer);
            }
        }
    }

    private void onTestGameButtonPressed() {
        Chess.getDisplayedGame().stop();

        BoardUISettings settings = configureSettings();
        createNewGame(getDefaultAgent(), getDefaultAgent(), SingleRookEndgame.randomSamplePosition(), new ChessBoard(Point2D.ZERO, false, false, settings), true);
    }

    public BoardUISettings configureSettings() {
        return new BoardUISettings();
    }

    public ChessGame createNewGame(Player whitePlayer, Player blackPlayer, ChessPosition startingPosition, ChessBoard board, boolean printMoves) {
        ChessGame game = new ChessGame(whitePlayer, blackPlayer, startingPosition, true);
        board.loadGame(game);
        Chess.loadGame(game);
        game.start();
        return game;
    }

    public ChessGame createNewGame(Player whitePlayer, Player blackPlayer, ChessBoard board, boolean printMoves) {
        ChessGame game = new ChessGame(whitePlayer, blackPlayer, true);
        board.loadGame(game);
        Chess.loadGame(game);
        game.start();
        return game;
    }

    public ChessGame createNewGame(Player whitePlayer, Player blackPlayer, boolean printMoves) {
        ChessGame game = new ChessGame(whitePlayer, blackPlayer, true);
        Chess.loadGame(game);
        game.start();
        return game;
    }

    public boolean doLegalMoveHighlights() {
        //
        return true;
        //
    }

    public static Player getDefaultAgent() {
        Strategy strategy = new PositionalStrategy();
        strategy.addTechnique(new SingleQueenEndgame());
        strategy.addTechnique(new SingleRookEndgame());
        strategy.addTechnique(new SinglePawnEndgame());
        return new Agent(strategy, 5, true);
    }

}

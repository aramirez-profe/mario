package es.sanalberto.adrian.mario;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(Game.W, Game.H);
        Game game = new Game(canvas);

        Scene scene = new Scene(new StackPane(canvas), Game.W, Game.H);
        scene.setOnKeyPressed(e -> game.keyPressed(e.getCode()));
        scene.setOnKeyReleased(e -> game.keyReleased(e.getCode()));

        stage.setTitle("Mario Clon");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();

        canvas.requestFocus();

        AnimationTimer timer = new AnimationTimer() {
            private long lastNanos = 0L;

            @Override
            public void handle(long now) {
                if (lastNanos == 0L) {
                    lastNanos = now;
                    game.render();
                    return;
                }

                double dt = (now - lastNanos) / 1_000_000_000.0;
                lastNanos = now;

                game.update(dt);
                game.render();
            }
        };
        timer.start();
    }
}

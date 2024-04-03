package main.java;

import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.StdErrLog;
import spark.Spark;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class GameServer {

    static final Map<String, WebSocketHandler> clients = new HashMap<>();
    static final Map<String, Player> players = new HashMap<>();

    static GameFrame gameFrame;
    static Game game;

    // Si true, empêche les joueurs de se connecter au jeu
    static boolean partieCommence = false ;

    public static void createBots(int numberOfBots) {


        for (int i = 0; i < numberOfBots; i++) {

            int x, y;
            boolean collision;
            do {
                collision = false;

                Random random = new Random();
                x = random.nextInt(IConfig.LARGEUR_FENETRE / 2 + 590) - (int) (IConfig.LARGEUR_FENETRE / 2) + 30;
                y = random.nextInt(IConfig.LONGUEUR_FENETRE / 2 + 260) - (int) (IConfig.LONGUEUR_FENETRE / 2) + 110;

                for (Player otherPlayer : GameServer.players.values()){
                    int distanceX = x - otherPlayer.getX();
                    int distanceY = y - otherPlayer.getY();
                    double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY);
                    if (distance < (IConfig.RADIUS * 2 + 2)) {
                        collision = true;
                        break;
                    }
                }

            } while (collision);

            String botId = "Bot_" + i;
            BotPlayer botPlayer = new BotPlayer(x, y, IConfig.SPEED);
            players.put(botId, botPlayer);

        }
    }

    public static void main(String[] args) {

        // Desactive les messages du log
        StdErrLog logger = new StdErrLog();
        logger.setDebugEnabled(false);
        Log.setLog(logger);
    	
    	// INITIALISATION DE L'API SPARK POUR GERER LES EVENEMENTS DES CLIENTS
        Spark.staticFiles.location("/public");
        Spark.webSocket("/ws", WebSocketHandler.class);
        Spark.init();
        Spark.awaitInitialization();
        
        game = new Game(players);
        gameFrame = new GameFrame(game);
        
        LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
        config.title = "InfectoFoli";
        config.width = IConfig.LARGEUR_FENETRE;
        config.height = IConfig.LONGUEUR_FENETRE;
        new LwjglApplication(gameFrame, config);

        createBots(99);
    }
}

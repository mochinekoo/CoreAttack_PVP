package mochineko.core_attack_pvp.listener;

import mochineko.core_attack_pvp.manager.ConfigManager;
import mochineko.core_attack_pvp.manager.GameManager;
import mochineko.core_attack_pvp.manager.TeamManager;
import mochineko.core_attack_pvp.status.GameStatus;
import mochineko.core_attack_pvp.status.GameTeam;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerRespawnEvent;

public class PlayerRespawnListener implements Listener {

    @EventHandler
    public void onRespawn(PlayerRespawnEvent event) {
        GameManager gameManager = GameManager.getInstance();
        TeamManager teamManager = TeamManager.getInstance();
        ConfigManager configManager = ConfigManager.getInstance();
        Player player = event.getPlayer();
        GameTeam playerTeam = teamManager.getJoinGameTeam(player);
        if (gameManager.getStatus() != GameStatus.RUNNING) return;
        if (playerTeam != null) {
            Location teamSpawn = configManager.getTeamSpawnLocation(playerTeam);
            event.setRespawnLocation(teamSpawn);
        }
    }
}

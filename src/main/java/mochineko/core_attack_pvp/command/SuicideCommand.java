package mochineko.core_attack_pvp.command;

import mochineko.core_attack_pvp.util.ChatUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SuicideCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender send, Command cmd, String label, String[] args) {
        if (cmd.getName().equalsIgnoreCase("suicide")) {
            if (!(send instanceof Player)) {
                ChatUtil.sendErrorMessage(send, "プレイヤー以外では実行することができません。");
                return false;
            }
            Player player = (Player) send;
            var inventory = player.getInventory();
            player.setHealth(0);
        }
        return false;
    }

}

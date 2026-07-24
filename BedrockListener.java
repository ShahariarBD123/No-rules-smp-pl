package me.shahariar.bedrockbreaker;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class BedrockListener implements Listener {

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBlockBreak(BlockBreakEvent event) {

        Player player = event.getPlayer();
        Block block = event.getBlock();

        // Only Bedrock
        if (block.getType() != Material.BEDROCK) {
            return;
        }

        // Permission
        if (!player.hasPermission("bedrockbreaker.break")) {
            return;
        }

        // Creative players break normally
        if (player.getGameMode() == GameMode.CREATIVE) {
            return;
        }

        // Void protection
        if (isVoidBedrock(block)) {
            event.setCancelled(true);
            player.sendMessage("§cYou cannot break this Bedrock.");
            return;
        }

        // Cancel vanilla breaking
        event.setCancelled(true);

        // No drops
        event.setDropItems(false);
        event.setExpToDrop(0);

        // Remove Bedrock
        block.setType(Material.AIR);
    }    private boolean isVoidBedrock(Block block) {

        int minY = block.getWorld().getMinHeight();

        // If this Bedrock is on the lowest build height,
        // protect it.
        if (block.getY() == minY) {
            return true;
        }

        Block below = block.getRelative(0, -1, 0);

        if (below.getY() < minY) {
            return true;
        }

        return false;
    }private boolean isVoidBedrock(Block block) {

    int minY = block.getWorld().getMinHeight();

    // নিচের দিকে খুঁজবে
    for (int y = block.getY() - 1; y >= minY; y--) {

        Material material = block.getWorld()
                .getBlockAt(block.getX(), y, block.getZ())
                .getType();

        // নিচে আরেকটি Bedrock থাকলে নিরাপদ
        if (material == Material.BEDROCK) {
            return false;
        }

        // অন্য যেকোনো ব্লক থাকলেও নিরাপদ
        if (!material.isAir()) {
            return false;
        }
    }

    // নিচে কিছুই না থাকলে Void
    return true;
          }
}

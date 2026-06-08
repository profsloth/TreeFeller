package com.brandon.treeFeller;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.HashSet;
import java.util.Set;

public class Chop implements Listener {

    //max logs broken at once
    private static final int MAX_LOGS = 40;

    //create method with block break event
    @EventHandler
    public void onChop(BlockBreakEvent event) {

        //Get block
        Block block = event.getBlock();

        //check if block is log
        if (!block.getType().name().endsWith("_LOG")){
            return;
        }

        //gets player
        Player player = event.getPlayer();

        // get tool
        Material tool = event.getPlayer().getInventory().getItemInMainHand().getType();

        //check if axe in hand
        if (!tool.name().endsWith("_AXE")) {
            return;
        }

        // create set to store logs, hashset prevents dupes
        Set<Block> logs = new HashSet<>();

        //search for connected logs
        findLogs(block, block.getType(), logs);

        //loop through discovered log
        for (Block log : logs) {

            //breaks log naturally aka drops and tool durability behave normally
            log.breakNaturally(player.getInventory().getItemInMainHand());

        }
    }

    /* Recursive search for connected logs

        block - current block being checked
        logType - type of log we're looking for
        logs - collection of logs already found

     */

    private void findLogs(Block block, Material logType, Set<Block> logs){

        //stop if too many logs are found, prevents lag
        if (logs.size() >= MAX_LOGS){
            return;
        }

        //if block was checked, stop to prevent infinite recursion
        if (logs.contains(block)){
            return;
        }

        //if block is not same type stop searching in that direction
        if (block.getType() != logType){
            return;
        }

        //add this log to collection
        logs.add(block);

        //check every block in 3x3x3 cube
        for (int x = -1; x <= 1; x++){

            for (int y = -1; y <= 1; y++){

                for (int z = -1; z <= 1; z++){

                    //skip center block, that's our current block
                    if (x == 0 && y == 0 && z == 0){
                        continue;
                    }

                    //get a neighboring block
                    Block nearby = block.getRelative(x, y, z);

                    //search that block as well
                    findLogs(nearby, logType, logs);
                }
            }
        }

    }
}

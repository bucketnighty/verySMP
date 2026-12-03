package com.verySMP;
import com.verySMP.commands.economy;
import com.verySMP.commands.homes;
import com.verySMP.commands.marketplace;
import com.verySMP.commands.rtp;
import com.verySMP.commands.teleport;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

public final class VerySMP extends JavaPlugin {
  @Override
  public void onEnable() {
    Economy eco = new economy(this);
    Marketplace market = new Marketplace(this);
    Teleport teleport = new teleport();
    Homes home = new homes(this);
    registerCommand("rtp", new rtp());
    registerCommand("ah", market);
    registerCommand("orders", market);
    registerCommand("pay", eco);
    registerCommand("balance", eco);
    registerCommand("moneyadd", eco);
    registerCommand("tpa", teleport);
    registerCommand("tpahere", teleport);
    registerCommand("tpaccept", teleport);
    registerCommand("tpadeny", teleport);
    registerCommand("tpacancel", teleport);
    registerCommand("sethome", home);
    registerCommand("home", home);
    registerCommand("delhome", home);
    registerCommand("homes", home);
    getLogger().info("Enabled");
  }
  @Override
  public void onDisable() {
    saveConfig();
    getLogger().info("Disabled");
  }
  public long getBalance(UUID playerId) {
    return getConfig().getLong("balances." + playerId, 0L);
  }
  public void deposit(UUID playerId, long cents) {
    getConfig().set("balances." + playerId, Math.addExact(getBalance(playerId), cents));
    savecConfig();
  }

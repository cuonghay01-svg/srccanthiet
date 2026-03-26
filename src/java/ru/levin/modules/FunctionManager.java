/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Comparator
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 *  ru.levin.modules.Type
 *  ru.levin.modules.combat.AntiBot
 *  ru.levin.modules.combat.AttackAura
 *  ru.levin.modules.combat.AttackExtend
 *  ru.levin.modules.combat.AutoExplosion
 *  ru.levin.modules.combat.AutoPotion
 *  ru.levin.modules.combat.AutoSwap
 *  ru.levin.modules.combat.AutoTotem
 *  ru.levin.modules.combat.Criticals
 *  ru.levin.modules.combat.CrystalAura
 *  ru.levin.modules.combat.HitBox
 *  ru.levin.modules.combat.NoFriendDamage
 *  ru.levin.modules.combat.SelfTrap
 *  ru.levin.modules.combat.SuperBow
 *  ru.levin.modules.combat.TargetStrafe
 *  ru.levin.modules.combat.Velocity
 *  ru.levin.modules.misc.AutoDuel
 *  ru.levin.modules.misc.AutoDuelBot
 *  ru.levin.modules.misc.DeathCoords
 *  ru.levin.modules.misc.DiscordRCP
 *  ru.levin.modules.misc.ElytraHelper
 *  ru.levin.modules.misc.FTHelper
 *  ru.levin.modules.misc.HWHelper
 *  ru.levin.modules.misc.NameProtect
 *  ru.levin.modules.misc.NoCommands
 *  ru.levin.modules.misc.Optimizer
 *  ru.levin.modules.misc.RWHelper
 *  ru.levin.modules.misc.ServerRPSpoff
 *  ru.levin.modules.misc.TPLoot
 *  ru.levin.modules.misc.Xray
 *  ru.levin.modules.movement.AirStuck
 *  ru.levin.modules.movement.AutoSprint
 *  ru.levin.modules.movement.Blink
 *  ru.levin.modules.movement.ElytraMotion
 *  ru.levin.modules.movement.ElytraRecast
 *  ru.levin.modules.movement.ElytraTarget
 *  ru.levin.modules.movement.Flight
 *  ru.levin.modules.movement.FreeLook
 *  ru.levin.modules.movement.NoSlow
 *  ru.levin.modules.movement.NoWeb
 *  ru.levin.modules.movement.Phase
 *  ru.levin.modules.movement.Speed
 *  ru.levin.modules.movement.Spider
 *  ru.levin.modules.movement.Strafe
 *  ru.levin.modules.movement.SuperFirework
 *  ru.levin.modules.movement.Timer
 *  ru.levin.modules.player.AutoAccept
 *  ru.levin.modules.player.AutoLeave
 *  ru.levin.modules.player.AutoMessage
 *  ru.levin.modules.player.AutoRespawn
 *  ru.levin.modules.player.AutoTool
 *  ru.levin.modules.player.ChestStealer
 *  ru.levin.modules.player.ClickAction
 *  ru.levin.modules.player.CustomCoolDown
 *  ru.levin.modules.player.EnderChestExploit
 *  ru.levin.modules.player.FreeCamera
 *  ru.levin.modules.player.GuiWalk
 *  ru.levin.modules.player.HighJump
 *  ru.levin.modules.player.InvseeExploit
 *  ru.levin.modules.player.ItemFixSwap
 *  ru.levin.modules.player.ItemScroller
 *  ru.levin.modules.player.MiddleClickFriend
 *  ru.levin.modules.player.MiddleClickPearl
 *  ru.levin.modules.player.NoDelay
 *  ru.levin.modules.player.NoInteract
 *  ru.levin.modules.player.NoPush
 *  ru.levin.modules.player.NoRayTrace
 *  ru.levin.modules.player.PerfectTime
 *  ru.levin.modules.player.RegionExploit
 *  ru.levin.modules.render.Arrows
 *  ru.levin.modules.render.AspectRatio
 *  ru.levin.modules.render.BlockHighLight
 *  ru.levin.modules.render.Breadcrumbs
 *  ru.levin.modules.render.CrossHair
 *  ru.levin.modules.render.ESP
 *  ru.levin.modules.render.ExtraTab
 *  ru.levin.modules.render.FullBright
 *  ru.levin.modules.render.HUD
 *  ru.levin.modules.render.ItemPhysic
 *  ru.levin.modules.render.JumpCircles
 *  ru.levin.modules.render.LittleSnickers
 *  ru.levin.modules.render.NameTags
 *  ru.levin.modules.render.NoRender
 *  ru.levin.modules.render.Particles
 *  ru.levin.modules.render.Prediction
 *  ru.levin.modules.render.SwingAnimations
 *  ru.levin.modules.render.TargetESP
 *  ru.levin.modules.render.Trails
 *  ru.levin.modules.render.ViewModel
 *  ru.levin.modules.render.World
 */
package ru.levin.modules;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import ru.levin.modules.Function;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AntiBot;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.combat.AttackExtend;
import ru.levin.modules.combat.AutoExplosion;
import ru.levin.modules.combat.AutoPotion;
import ru.levin.modules.combat.AutoSwap;
import ru.levin.modules.combat.AutoTotem;
import ru.levin.modules.combat.Criticals;
import ru.levin.modules.combat.CrystalAura;
import ru.levin.modules.combat.HitBox;
import ru.levin.modules.combat.NoFriendDamage;
import ru.levin.modules.combat.SelfTrap;
import ru.levin.modules.combat.SuperBow;
import ru.levin.modules.combat.TargetStrafe;
import ru.levin.modules.combat.Velocity;
import ru.levin.modules.misc.AutoDuel;
import ru.levin.modules.misc.AutoDuelBot;
import ru.levin.modules.misc.ClientSounds;
import ru.levin.modules.misc.DeathCoords;
import ru.levin.modules.misc.DiscordRCP;
import ru.levin.modules.misc.ElytraHelper;
import ru.levin.modules.misc.FTHelper;
import ru.levin.modules.misc.Globals;
import ru.levin.modules.misc.HWHelper;
import ru.levin.modules.misc.IRC;
import ru.levin.modules.misc.NameProtect;
import ru.levin.modules.misc.NoCommands;
import ru.levin.modules.misc.Optimizer;
import ru.levin.modules.misc.RWHelper;
import ru.levin.modules.misc.ServerRPSpoff;
import ru.levin.modules.misc.TPLoot;
import ru.levin.modules.misc.UnHook;
import ru.levin.modules.misc.Xray;
import ru.levin.modules.movement.AirStuck;
import ru.levin.modules.movement.AutoSprint;
import ru.levin.modules.movement.Blink;
import ru.levin.modules.movement.ElytraMotion;
import ru.levin.modules.movement.ElytraRecast;
import ru.levin.modules.movement.ElytraTarget;
import ru.levin.modules.movement.Flight;
import ru.levin.modules.movement.FreeLook;
import ru.levin.modules.movement.NoSlow;
import ru.levin.modules.movement.NoWeb;
import ru.levin.modules.movement.Phase;
import ru.levin.modules.movement.Speed;
import ru.levin.modules.movement.Spider;
import ru.levin.modules.movement.Strafe;
import ru.levin.modules.movement.SuperFirework;
import ru.levin.modules.movement.Timer;
import ru.levin.modules.player.AutoAccept;
import ru.levin.modules.player.AutoLeave;
import ru.levin.modules.player.AutoMessage;
import ru.levin.modules.player.AutoRespawn;
import ru.levin.modules.player.AutoTool;
import ru.levin.modules.player.ChestStealer;
import ru.levin.modules.player.ClickAction;
import ru.levin.modules.player.CustomCoolDown;
import ru.levin.modules.player.EnderChestExploit;
import ru.levin.modules.player.FreeCamera;
import ru.levin.modules.player.GuiWalk;
import ru.levin.modules.player.HighJump;
import ru.levin.modules.player.InvseeExploit;
import ru.levin.modules.player.ItemFixSwap;
import ru.levin.modules.player.ItemScroller;
import ru.levin.modules.player.MiddleClickFriend;
import ru.levin.modules.player.MiddleClickPearl;
import ru.levin.modules.player.NoDelay;
import ru.levin.modules.player.NoInteract;
import ru.levin.modules.player.NoPush;
import ru.levin.modules.player.NoRayTrace;
import ru.levin.modules.player.PerfectTime;
import ru.levin.modules.player.RegionExploit;
import ru.levin.modules.render.Arrows;
import ru.levin.modules.render.AspectRatio;
import ru.levin.modules.render.BlockESP;
import ru.levin.modules.render.BlockHighLight;
import ru.levin.modules.render.Breadcrumbs;
import ru.levin.modules.render.ClickGUI;
import ru.levin.modules.render.CrossHair;
import ru.levin.modules.render.ESP;
import ru.levin.modules.render.ExtraTab;
import ru.levin.modules.render.FullBright;
import ru.levin.modules.render.HUD;
import ru.levin.modules.render.ItemPhysic;
import ru.levin.modules.render.JumpCircles;
import ru.levin.modules.render.LittleSnickers;
import ru.levin.modules.render.NameTags;
import ru.levin.modules.render.NoRender;
import ru.levin.modules.render.Particles;
import ru.levin.modules.render.Prediction;
import ru.levin.modules.render.SwingAnimations;
import ru.levin.modules.render.TargetESP;
import ru.levin.modules.render.Trails;
import ru.levin.modules.render.ViewModel;
import ru.levin.modules.render.World;

public class FunctionManager {
    public static final List<Function> functions = new CopyOnWriteArrayList();
    public final ClickGUI clickGUI;
    public final Optimizer optimizer;
    public final ClientSounds clientSounds;
    public final ElytraTarget elytraTarget;
    public final SuperFirework superFirework;
    public final AttackAura attackAura;
    public final CrystalAura crystalAura;
    public final NoFriendDamage noFriendDamage;
    public final HitBox xbox;
    public final NoCommands noCommands;
    public final SwingAnimations swingAnimations;
    public final ViewModel viewModel;
    public final NoPush noPush;
    public final FreeCamera freeCamera;
    public final HUD hud;
    public final NoRender noRender;
    public final NameProtect nameProtect;
    public final NoInteract noInteract;
    public final ItemScroller itemScroller;
    public final NoSlow noSlow;
    public final LittleSnickers littleSnickers;
    public final UnHook unHook;
    public final FullBright fullBright;
    public final ItemPhysic itemPhysic;
    public final AutoPotion autoPotion;
    public final GuiWalk guiWalk;
    public final ExtraTab extraTab;
    public final FreeLook freeLook;
    public final AntiBot antiBot;
    public final AutoExplosion autoExplosion;
    public final Arrows arrows;
    public final CustomCoolDown customCoolDown;
    public final Blink blink;
    public final NameTags nameTags;
    public final BlockESP blockESP;
    public final ChestStealer chestStealer;
    public final AspectRatio aspectRatio;
    public final World customWorld;
    public final NoRayTrace noRayTrace;
    public final IRC irc;
    public final ClickAction clickAction;
    public final Phase phase;
    public final TargetStrafe targetStrafe;
    public final Globals globals;
    public final AutoSprint autoSprint;
    public final Speed speed;
    public final CrossHair crossHair;
    public final SelfTrap selfTrap;
    public final AutoTotem autoTotem;
    public final BlockHighLight blockHighLight;

    public FunctionManager() {
        Object[] arrobject = new Function[95];
        arrobject[0] = new Criticals();
        this.targetStrafe = new TargetStrafe();
        arrobject[1] = this.targetStrafe;
        this.noFriendDamage = new NoFriendDamage();
        arrobject[2] = this.noFriendDamage;
        this.autoExplosion = new AutoExplosion();
        arrobject[3] = this.autoExplosion;
        arrobject[4] = new AttackExtend();
        this.attackAura = new AttackAura();
        arrobject[5] = this.attackAura;
        this.crystalAura = new CrystalAura();
        arrobject[6] = this.crystalAura;
        this.selfTrap = new SelfTrap();
        arrobject[7] = this.selfTrap;
        this.autoPotion = new AutoPotion();
        arrobject[8] = this.autoPotion;
        this.autoTotem = new AutoTotem();
        arrobject[9] = this.autoTotem;
        arrobject[10] = new AutoSwap();
        arrobject[11] = new SuperBow();
        this.xbox = new HitBox();
        arrobject[12] = this.xbox;
        this.antiBot = new AntiBot();
        arrobject[13] = this.antiBot;
        arrobject[14] = new Velocity();
        this.unHook = new UnHook();
        arrobject[15] = this.unHook;
        this.optimizer = new Optimizer();
        arrobject[16] = this.optimizer;
        this.clientSounds = new ClientSounds();
        arrobject[17] = this.clientSounds;
        arrobject[18] = new DeathCoords();
        arrobject[19] = new ServerRPSpoff();
        arrobject[20] = new Xray();
        arrobject[21] = new ElytraHelper();
        arrobject[22] = new FTHelper();
        arrobject[23] = new HWHelper();
        arrobject[24] = new RWHelper();
        arrobject[25] = new AutoDuel();
        arrobject[26] = new AutoDuelBot();
        arrobject[27] = new DiscordRCP();
        this.globals = new Globals();
        arrobject[28] = this.globals;
        this.irc = new IRC();
        arrobject[29] = this.irc;
        this.nameProtect = new NameProtect();
        arrobject[30] = this.nameProtect;
        this.noCommands = new NoCommands();
        arrobject[31] = this.noCommands;
        this.blink = new Blink();
        arrobject[32] = this.blink;
        this.phase = new Phase();
        arrobject[33] = this.phase;
        this.autoSprint = new AutoSprint();
        arrobject[34] = this.autoSprint;
        arrobject[35] = new HighJump();
        arrobject[36] = new Flight();
        this.elytraTarget = new ElytraTarget();
        arrobject[37] = this.elytraTarget;
        arrobject[38] = new ElytraRecast();
        arrobject[39] = new ElytraMotion();
        this.superFirework = new SuperFirework();
        arrobject[40] = this.superFirework;
        this.freeLook = new FreeLook();
        arrobject[41] = this.freeLook;
        this.speed = new Speed();
        arrobject[42] = this.speed;
        arrobject[43] = new Strafe();
        arrobject[44] = new Spider();
        arrobject[45] = new AirStuck();
        this.noSlow = new NoSlow();
        arrobject[46] = this.noSlow;
        arrobject[47] = new Timer();
        arrobject[48] = new NoWeb();
        this.guiWalk = new GuiWalk();
        arrobject[49] = this.guiWalk;
        arrobject[50] = new NoDelay();
        arrobject[51] = new AutoLeave();
        arrobject[52] = new AutoMessage();
        this.clickAction = new ClickAction();
        arrobject[53] = this.clickAction;
        this.itemScroller = new ItemScroller();
        arrobject[54] = this.itemScroller;
        arrobject[55] = new ItemFixSwap();
        arrobject[56] = new PerfectTime();
        this.noRayTrace = new NoRayTrace();
        arrobject[57] = this.noRayTrace;
        this.noPush = new NoPush();
        arrobject[58] = this.noPush;
        arrobject[59] = new AutoRespawn();
        arrobject[60] = new AutoTool();
        this.freeCamera = new FreeCamera();
        arrobject[61] = this.freeCamera;
        this.customCoolDown = new CustomCoolDown();
        arrobject[62] = this.customCoolDown;
        arrobject[63] = new MiddleClickFriend();
        arrobject[64] = new MiddleClickPearl();
        this.noInteract = new NoInteract();
        arrobject[65] = this.noInteract;
        this.chestStealer = new ChestStealer();
        arrobject[66] = this.chestStealer;
        arrobject[67] = new EnderChestExploit();
        arrobject[68] = new InvseeExploit();
        arrobject[69] = new RegionExploit();
        this.clickGUI = new ClickGUI();
        arrobject[70] = this.clickGUI;
        this.hud = new HUD();
        arrobject[71] = this.hud;
        this.swingAnimations = new SwingAnimations();
        arrobject[72] = this.swingAnimations;
        this.viewModel = new ViewModel();
        arrobject[73] = this.viewModel;
        this.aspectRatio = new AspectRatio();
        arrobject[74] = this.aspectRatio;
        this.crossHair = new CrossHair();
        arrobject[75] = this.crossHair;
        this.fullBright = new FullBright();
        arrobject[76] = this.fullBright;
        this.customWorld = new World();
        arrobject[77] = this.customWorld;
        this.noRender = new NoRender();
        arrobject[78] = this.noRender;
        this.blockESP = new BlockESP();
        arrobject[79] = this.blockESP;
        this.itemPhysic = new ItemPhysic();
        arrobject[80] = this.itemPhysic;
        this.extraTab = new ExtraTab();
        arrobject[81] = this.extraTab;
        this.arrows = new Arrows();
        arrobject[82] = this.arrows;
        arrobject[83] = new ESP();
        this.nameTags = new NameTags();
        arrobject[84] = this.nameTags;
        arrobject[85] = new Prediction();
        this.blockHighLight = new BlockHighLight();
        arrobject[86] = this.blockHighLight;
        arrobject[87] = new AutoAccept();
        arrobject[88] = new JumpCircles();
        arrobject[89] = new Breadcrumbs();
        arrobject[90] = new Trails();
        arrobject[91] = new Particles();
        arrobject[92] = new TargetESP();
        arrobject[93] = new TPLoot();
        this.littleSnickers = new LittleSnickers();
        arrobject[94] = this.littleSnickers;
        functions.addAll((Collection)Arrays.asList((Object[])arrobject));
    }

    public List<Function> getFunctions() {
        return functions;
    }

    public List<Function> getFunctions(Type category) {
        ArrayList functions = new ArrayList();
        for (Function function : this.getFunctions()) {
            if (function.getCategory() != category) continue;
            functions.add((Object)function);
        }
        functions.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
        return functions;
    }

    public static Function get(String name) {
        for (Function function : functions) {
            if (function == null || !function.name.equalsIgnoreCase(name)) continue;
            return function;
        }
        return null;
    }
}


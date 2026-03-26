/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_2680
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 *  net.minecraft.class_7922
 *  net.minecraft.class_7923
 *  ru.levin.modules.FunctionAnnotation
 *  ru.levin.modules.Type
 *  ru.levin.modules.setting.BooleanSetting
 *  ru.levin.modules.setting.SliderSetting
 *  ru.levin.util.render.RenderUtil$render3D
 */
package ru.levin.modules.render;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.render.RenderUtil;

@FunctionAnnotation(name="BlockESP", desc="\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0435\u0442 \u0441\u0443\u043d\u0434\u0443\u043a\u0438, \u043f\u0435\u0447\u043a\u0438, \u0441\u043f\u0430\u0432\u043d\u0435\u0440\u044b \u0438 \u0434\u0440.", type=Type.Render)
public class BlockESP
extends Function {
    private final SliderSetting radius = new SliderSetting("\u0420\u0430\u0434\u0438\u0443\u0441", 20.0, 1.0, 30.0, 1.0);
    private final BooleanSetting chest = new BooleanSetting("\u0421\u0443\u043d\u0434\u0443\u043a\u0438", true);
    private final BooleanSetting furnace = new BooleanSetting("\u041f\u0435\u0447\u043a\u0438", true);
    private final BooleanSetting spawner = new BooleanSetting("\u0421\u043f\u0430\u0432\u043d\u0435\u0440\u044b", true);
    private final BooleanSetting brewingStand = new BooleanSetting("\u0412\u0430\u0440\u043e\u0447\u043d\u044b\u0435", true);
    private final BooleanSetting enderChest = new BooleanSetting("\u042d\u043d\u0434\u0435\u0440 \u0441\u0443\u043d\u0434\u0443\u043a\u0438", true);
    private final BooleanSetting detectorRail = new BooleanSetting("\u0414\u0435\u0442\u0435\u043a\u0442\u043e\u0440 \u0440\u0435\u043b\u044c\u0441", true);
    private final Map<String, Color> customBlocks = new HashMap();

    public BlockESP() {
        this.addSettings(new Setting[]{this.radius, this.chest, this.furnace, this.spawner, this.brewingStand, this.enderChest, this.detectorRail});
    }

    public void addCustomBlock(String blockId, Color color) {
        class_2248 block = (class_2248)class_7923.field_41175.method_63535(class_2960.method_60654((String)blockId));
        if (block != class_2246.field_10124) {
            this.customBlocks.put((Object)blockId, (Object)color);
        }
    }

    public void removeCustomBlock(String blockId) {
        this.customBlocks.remove((Object)blockId);
    }

    public Map<String, Color> getCustomBlocks() {
        return this.customBlocks;
    }

    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventRender3D)) {
            return;
        }
        int r = this.radius.get().intValue();
        class_2338 playerPos = BlockESP.mc.field_1724.method_24515();
        for (int x = playerPos.method_10263() - r; x <= playerPos.method_10263() + r; ++x) {
            for (int y = playerPos.method_10264() - r; y <= playerPos.method_10264() + r; ++y) {
                for (int z = playerPos.method_10260() - r; z <= playerPos.method_10260() + r; ++z) {
                    class_2338 pos = new class_2338(x, y, z);
                    class_2680 state = BlockESP.mc.field_1687.method_8320(pos);
                    class_238 box = new class_238(pos).method_1011(0.01);
                    if (this.chest.get() && (state.method_26204() == class_2246.field_10034 || state.method_26204() == class_2246.field_10380)) {
                        RenderUtil.render3D.drawHoleOutline((class_238)box, (int)new Color(139, 69, 19, 150).getRGB(), (float)2.0f);
                        continue;
                    }
                    if (this.furnace.get() && (state.method_26204() == class_2246.field_10181 || state.method_26204() == class_2246.field_16333 || state.method_26204() == class_2246.field_16334)) {
                        RenderUtil.render3D.drawHoleOutline((class_238)box, (int)new Color(128, 128, 128, 150).getRGB(), (float)2.0f);
                        continue;
                    }
                    if (this.spawner.get() && state.method_26204() == class_2246.field_10260) {
                        RenderUtil.render3D.drawHoleOutline((class_238)box, (int)new Color(255, 0, 255, 150).getRGB(), (float)2.0f);
                        continue;
                    }
                    if (this.brewingStand.get() && state.method_26204() == class_2246.field_10333) {
                        RenderUtil.render3D.drawHoleOutline((class_238)box, (int)new Color(0, 191, 255, 150).getRGB(), (float)2.0f);
                        continue;
                    }
                    if (this.enderChest.get() && state.method_26204() == class_2246.field_10443) {
                        RenderUtil.render3D.drawHoleOutline((class_238)box, (int)new Color(75, 0, 130, 150).getRGB(), (float)2.0f);
                        continue;
                    }
                    if (this.detectorRail.get() && state.method_26204() == class_2246.field_10025) {
                        RenderUtil.render3D.drawHoleOutline((class_238)box, (int)new Color(255, 165, 0, 150).getRGB(), (float)2.0f);
                        continue;
                    }
                    String id = class_7923.field_41175.method_10221((Object)state.method_26204()).toString();
                    Color c = (Color)this.customBlocks.get((Object)id);
                    if (c == null) continue;
                    RenderUtil.render3D.drawHoleOutline((class_238)box, (int)c.getRGB(), (float)2.0f);
                }
            }
        }
    }
}


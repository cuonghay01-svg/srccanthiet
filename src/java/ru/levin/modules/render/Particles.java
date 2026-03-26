/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.platform.GlStateManager$class_4534
 *  com.mojang.blaze3d.platform.GlStateManager$class_4535
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.lang.Boolean
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.function.Consumer
 *  java.util.function.Predicate
 *  java.util.function.Supplier
 *  net.minecraft.class_10142
 *  net.minecraft.class_10156
 *  net.minecraft.class_1297
 *  net.minecraft.class_1922
 *  net.minecraft.class_2338
 *  net.minecraft.class_243
 *  net.minecraft.class_2680
 *  net.minecraft.class_287
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 *  net.minecraft.class_757
 *  net.minecraft.class_7833
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 */
package ru.levin.modules.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.player.EventAttack;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.IMinecraft;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.math.MathUtil;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.providers.ResourceProvider;

@FunctionAnnotation(name="Particles", desc="\u041a\u0440\u0430\u0441\u0438\u0432\u044b\u0435 \u043a\u0430\u0440\u0442\u0438\u043d\u043a\u0438 \u0432 \u0432\u043e\u0437\u0434\u0443\u0445\u0435", type=Type.Render)
public class Particles
extends Function {
    private final MultiSetting types = new MultiSetting("\u0422\u0438\u043f\u044b", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0423\u0440\u043e\u043d", "\u041c\u0438\u0440"}), new String[]{"\u0423\u0440\u043e\u043d", "\u041c\u0438\u0440"});
    private final ModeSetting mode = new ModeSetting("\u0422\u0435\u043a\u0441\u0442\u0443\u0440\u0430", "\u0417\u0432\u0435\u0437\u0434\u0430", "\u041a\u043e\u0440\u043e\u043d\u0430", "\u0414\u043e\u043b\u043b\u0430\u0440", "\u0421\u0432\u0435\u0442\u043b\u044f\u0447\u043e\u043a", "\u0421\u0435\u0440\u0434\u0446\u0435", "\u041c\u043e\u043b\u043d\u0438\u044f", "\u041b\u0438\u043d\u0438\u044f", "\u0422\u043e\u0447\u043a\u0430", "\u0420\u043e\u043c\u0431", "\u0421\u043d\u0435\u0436\u0438\u043d\u043a\u0430", "\u0418\u0441\u043a\u0440\u0430", "\u0417\u0432\u0435\u0437\u0434\u0430");
    private final SliderSetting countDamage = new SliderSetting("\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u043f\u0440\u0438 \u0443\u0440\u043e\u043d\u0435", 20.0, 5.0, 50.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.types.get("\u0423\u0440\u043e\u043d")));
    private final SliderSetting countWorld = new SliderSetting("\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u0432 \u043c\u0438\u0440\u0435", 12.0, 2.0, 15.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.types.get("\u041c\u0438\u0440")));
    private final SliderSetting sizeDamage = new SliderSetting("\u0420\u0430\u0437\u043c\u0435\u0440 \u043f\u0440\u0438 \u0443\u0440\u043e\u043d\u0435", 0.30000001192092896, 0.10000000149011612, 0.6000000238418579, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.types.get("\u0423\u0440\u043e\u043d")));
    private final SliderSetting sizeWorld = new SliderSetting("\u0420\u0430\u0437\u043c\u0435\u0440 \u0432 \u043c\u0438\u0440\u0435", 1.100000023841858, 0.10000000149011612, 1.2000000476837158, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.types.get("\u041c\u0438\u0440")));
    private final SliderSetting sila = new SliderSetting("\u0421\u0438\u043b\u0430 \u0440\u0430\u0437\u0431\u0440\u043e\u0441\u0430", 0.20000000298023224, 0.10000000149011612, 0.5, 0.10000000149011612);
    private final SliderSetting time = new SliderSetting("\u0412\u0440\u0435\u043c\u044f \u0436\u0438\u0437\u043d\u0438", 4000.0, 500.0, 8000.0, 100.0);
    private final SliderSetting speedMultiplier = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 1.2000000476837158, 0.10000000149011612, 3.0, 0.10000000149011612);
    private final BooleanSetting randomRotation = new BooleanSetting("\u0420\u0430\u043d\u0434\u043e\u043c\u043d\u044b\u0439 \u043f\u043e\u0432\u043e\u0440\u043e\u0442", true);
    private final ArrayList<World> worldParticles = new ArrayList();
    private final ArrayList<Damage> damageParticles = new ArrayList();
    private static final Map<String, class_2960> TEXTURES = new HashMap();

    public Particles() {
        this.addSettings(this.types, this.mode, this.countDamage, this.countWorld, this.sizeDamage, this.sizeWorld, this.sila, this.time, this.speedMultiplier, this.randomRotation);
    }

    @Override
    public void onEvent(Event event) {
        if (this.types.get("\u041c\u0438\u0440")) {
            if (event instanceof EventUpdate) {
                this.worldParticles.removeIf(World::tick);
                float con = this.countWorld.get().floatValue() * 100.0f;
                int j = this.worldParticles.size();
                while ((float)j < con) {
                    boolean drop;
                    this.worldParticles.add((Object)new World((float)(Particles.mc.field_1724.method_23317() + (double)MathUtil.random(-48.0f, 48.0f)), (float)(Particles.mc.field_1724.method_23318() + (double)MathUtil.random(2.0f, 48.0f)), (float)(Particles.mc.field_1724.method_23321() + (double)MathUtil.random(-48.0f, 48.0f)), (drop = false) ? 0.0f : MathUtil.random(-0.4f, 0.4f), drop ? MathUtil.random(-0.2f, -0.05f) : MathUtil.random(-0.1f, 0.1f), drop ? 0.0f : MathUtil.random(-0.4f, 0.4f)));
                    ++j;
                }
            }
            if (event instanceof EventRender3D) {
                EventRender3D e = (EventRender3D)event;
                e.getMatrixStack().method_22903();
                RenderUtil.enableRender(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask((boolean)false);
                RenderSystem.setShader((class_10156)class_10142.field_53880);
                class_287 bufferBuilder = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
                this.worldParticles.forEach(p -> p.render(bufferBuilder));
                RenderUtil.render3D.endBuilding(bufferBuilder);
                RenderSystem.depthMask((boolean)true);
                RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA);
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
                e.getMatrixStack().method_22909();
            }
        }
        if (this.types.get("\u0423\u0440\u043e\u043d")) {
            if (event instanceof EventUpdate) {
                this.damageParticles.removeIf(Damage::tick);
            } else if (event instanceof EventAttack) {
                EventAttack eventAttack = (EventAttack)event;
                class_1297 target = eventAttack.getTarget();
                if (target == null) {
                    return;
                }
                double x = target.method_23317();
                double y = target.method_23318() + 0.5;
                double z = target.method_23321();
                float con = this.countDamage.get().floatValue();
                int i = 0;
                while ((float)i < con) {
                    float motionX = MathUtil.random(-this.sila.get().floatValue(), this.sila.get().floatValue()) * this.speedMultiplier.get().floatValue();
                    float motionZ = MathUtil.random(-this.sila.get().floatValue(), this.sila.get().floatValue()) * this.speedMultiplier.get().floatValue();
                    float motionY = MathUtil.random(-0.05f, -0.1f);
                    float rotation = this.randomRotation.get() ? MathUtil.random(0.0f, 360.0f) : 0.0f;
                    int color = ColorUtil.getColorStyle((int)(Math.random() * 360.0));
                    this.damageParticles.add((Object)new Damage((float)x, (float)y, (float)z, motionX, motionY *= this.speedMultiplier.get().floatValue(), motionZ, this.time.get().longValue(), color, rotation));
                    ++i;
                }
            } else if (event instanceof EventRender3D) {
                EventRender3D e = (EventRender3D)event;
                class_4587 matrixStack = e.getMatrixStack();
                matrixStack.method_22903();
                RenderUtil.enableRender(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE);
                RenderSystem.enableDepthTest();
                RenderSystem.depthMask((boolean)false);
                RenderSystem.setShader((class_10156)class_10142.field_53880);
                class_287 bufferBuilder = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
                class_2960 tex = (class_2960)TEXTURES.getOrDefault((Object)this.mode.get(), (Object)((class_2960)TEXTURES.get((Object)"\u0417\u0432\u0435\u0437\u0434\u0430")));
                RenderSystem.setShaderTexture((int)0, (class_2960)tex);
                this.damageParticles.forEach(p -> p.render(bufferBuilder));
                RenderUtil.render3D.endBuilding(bufferBuilder);
                RenderSystem.depthMask((boolean)true);
                RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA);
                RenderSystem.disableDepthTest();
                RenderSystem.disableBlend();
                matrixStack.method_22909();
            }
        }
    }

    static {
        TEXTURES.put((Object)"\u041a\u043e\u0440\u043e\u043d\u0430", (Object)ResourceProvider.crown);
        TEXTURES.put((Object)"\u0414\u043e\u043b\u043b\u0430\u0440", (Object)ResourceProvider.dollar);
        TEXTURES.put((Object)"\u0421\u0432\u0435\u0442\u043b\u044f\u0447\u043e\u043a", (Object)ResourceProvider.firefly);
        TEXTURES.put((Object)"\u0421\u0435\u0440\u0434\u0446\u0435", (Object)ResourceProvider.heart);
        TEXTURES.put((Object)"\u041c\u043e\u043b\u043d\u0438\u044f", (Object)ResourceProvider.lightning);
        TEXTURES.put((Object)"\u041b\u0438\u043d\u0438\u044f", (Object)ResourceProvider.line);
        TEXTURES.put((Object)"\u0422\u043e\u0447\u043a\u0430", (Object)ResourceProvider.point);
        TEXTURES.put((Object)"\u0420\u043e\u043c\u0431", (Object)ResourceProvider.rhombus);
        TEXTURES.put((Object)"\u0421\u043d\u0435\u0436\u0438\u043d\u043a\u0430", (Object)ResourceProvider.snowflake);
        TEXTURES.put((Object)"\u0418\u0441\u043a\u0440\u0430", (Object)ResourceProvider.spark);
        TEXTURES.put((Object)"\u0417\u0432\u0435\u0437\u0434\u0430", (Object)ResourceProvider.star);
    }

    public class World {
        protected float prevposX;
        protected float prevposY;
        protected float prevposZ;
        protected float posX;
        protected float posY;
        protected float posZ;
        protected float motionX;
        protected float motionY;
        protected float motionZ;
        protected int age;
        protected int maxAge;

        public World(float posX, float posY, float posZ, float motionX, float motionY, float motionZ) {
            this.posX = posX;
            this.posY = posY;
            this.posZ = posZ;
            this.prevposX = posX;
            this.prevposY = posY;
            this.prevposZ = posZ;
            this.motionX = motionX;
            this.motionY = motionY;
            this.motionZ = motionZ;
            this.maxAge = this.age = (int)MathUtil.random(100.0f, 300.0f);
        }

        public boolean tick() {
            this.age = IMinecraft.mc.field_1724.method_5649((double)this.posX, (double)this.posY, (double)this.posZ) > 4096.0 ? (this.age -= 8) : --this.age;
            if (this.age < 0) {
                return true;
            }
            this.prevposX = this.posX;
            this.prevposY = this.posY;
            this.prevposZ = this.posZ;
            this.posX += this.motionX;
            this.posY += this.motionY;
            this.posZ += this.motionZ;
            this.motionX *= 0.9f;
            this.motionY *= 0.9f;
            this.motionZ *= 0.9f;
            this.motionY -= 0.001f;
            return false;
        }

        public void render(class_287 bufferBuilder) {
            class_2960 tex = (class_2960)Particles.TEXTURES.getOrDefault((Object)Particles.this.mode.get(), (Object)((class_2960)Particles.TEXTURES.get((Object)"\u0417\u0432\u0435\u0437\u0434\u0430")));
            RenderSystem.setShaderTexture((int)0, (class_2960)tex);
            class_4184 camera = IMinecraft.mc.field_1773.method_19418();
            int color1 = ColorUtil.getColorStyle(this.age * 2);
            class_243 pos = RenderUtil.interpolatePos(this.prevposX, this.prevposY, this.prevposZ, this.posX, this.posY, this.posZ);
            class_4587 matrices = new class_4587();
            matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
            matrices.method_22907(class_7833.field_40716.rotationDegrees(camera.method_19330() + 180.0f));
            matrices.method_22904(pos.field_1352, pos.field_1351, pos.field_1350);
            matrices.method_22907(class_7833.field_40716.rotationDegrees(-camera.method_19330()));
            matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
            Matrix4f matrix1 = matrices.method_23760().method_23761();
            float size = Particles.this.sizeWorld.get().floatValue();
            bufferBuilder.method_22918(matrix1, 0.0f, -size, 0.0f).method_22913(0.0f, 1.0f).method_39415(RenderUtil.injectAlpha(color1, (int)(255.0f * ((float)this.age / (float)this.maxAge))));
            bufferBuilder.method_22918(matrix1, -size, -size, 0.0f).method_22913(1.0f, 1.0f).method_39415(RenderUtil.injectAlpha(color1, (int)(255.0f * ((float)this.age / (float)this.maxAge))));
            bufferBuilder.method_22918(matrix1, -size, 0.0f, 0.0f).method_22913(1.0f, 0.0f).method_39415(RenderUtil.injectAlpha(color1, (int)(255.0f * ((float)this.age / (float)this.maxAge))));
            bufferBuilder.method_22918(matrix1, 0.0f, 0.0f, 0.0f).method_22913(0.0f, 0.0f).method_39415(RenderUtil.injectAlpha(color1, (int)(255.0f * ((float)this.age / (float)this.maxAge))));
        }
    }

    public class Damage {
        private float prevposX;
        private float prevposY;
        private float prevposZ;
        private float posX;
        private float posY;
        private float posZ;
        private float motionX;
        private float motionY;
        private float motionZ;
        private final long createdTime;
        private final long maxAge;
        private int currentColor;
        private final float rotation;

        public Damage(float posX, float posY, float posZ, float motionX, float motionY, float motionZ, long maxAge, int color, float rotation) {
            this.posX = this.prevposX = posX;
            this.posY = this.prevposY = posY;
            this.posZ = this.prevposZ = posZ;
            this.motionX = motionX;
            this.motionY = motionY;
            this.motionZ = motionZ;
            this.createdTime = System.currentTimeMillis();
            this.maxAge = maxAge;
            this.currentColor = color;
            this.rotation = rotation;
        }

        public boolean tick() {
            long now = System.currentTimeMillis();
            if (now - this.createdTime > this.maxAge) {
                return true;
            }
            this.prevposX = this.posX;
            this.prevposY = this.posY;
            this.prevposZ = this.posZ;
            for (int i = 0; i < 4; ++i) {
                this.tryMove(this.motionX / 4.0f, this.motionY / 4.0f, this.motionZ / 4.0f);
            }
            this.motionX *= 0.97f;
            this.motionY *= 0.97f;
            this.motionZ *= 0.97f;
            return false;
        }

        private boolean isSolid(float x, float y, float z) {
            class_2338 pos = new class_2338((int)Math.floor((double)x), (int)Math.floor((double)y), (int)Math.floor((double)z));
            return IMinecraft.mc.field_1687 != null && IMinecraft.mc.field_1687.method_8320(pos).method_26234((class_1922)IMinecraft.mc.field_1687, pos);
        }

        private void tryMove(float dx, float dy, float dz) {
            float newX = this.posX + dx;
            float newY = this.posY + dy;
            float newZ = this.posZ + dz;
            if (!this.isSolid(newX, this.posY, this.posZ)) {
                this.posX = newX;
            } else {
                this.motionX *= -0.4f;
            }
            if (!this.isSolid(this.posX, newY, this.posZ)) {
                this.posY = newY;
            } else {
                this.motionY *= -0.4f;
            }
            if (!this.isSolid(this.posX, this.posY, newZ)) {
                this.posZ = newZ;
            } else {
                this.motionZ *= -0.4f;
            }
        }

        public void render(class_287 bufferBuilder) {
            class_4184 camera = IMinecraft.mc.field_1773.method_19418();
            class_243 pos = RenderUtil.interpolatePos(this.prevposX, this.prevposY, this.prevposZ, this.posX, this.posY, this.posZ);
            class_4587 matrices = new class_4587();
            matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
            matrices.method_22907(class_7833.field_40716.rotationDegrees(camera.method_19330() + 180.0f));
            matrices.method_22904(pos.field_1352, pos.field_1351, pos.field_1350);
            matrices.method_22907(class_7833.field_40716.rotationDegrees(-camera.method_19330()));
            matrices.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
            matrices.method_22907(class_7833.field_40718.rotation(this.rotation));
            float alpha = Math.max((float)0.0f, (float)(1.0f - (float)(System.currentTimeMillis() - this.createdTime) / (float)this.maxAge));
            int colorWithAlpha = RenderUtil.injectAlpha(this.currentColor, (int)(255.0f * alpha));
            Matrix4f matrix = matrices.method_23760().method_23761();
            float s = Particles.this.sizeDamage.get().floatValue();
            bufferBuilder.method_22918(matrix, 0.0f, -s, 0.0f).method_22913(0.0f, 1.0f).method_39415(colorWithAlpha);
            bufferBuilder.method_22918(matrix, -s, -s, 0.0f).method_22913(1.0f, 1.0f).method_39415(colorWithAlpha);
            bufferBuilder.method_22918(matrix, -s, 0.0f, 0.0f).method_22913(1.0f, 0.0f).method_39415(colorWithAlpha);
            bufferBuilder.method_22918(matrix, 0.0f, 0.0f, 0.0f).method_22913(0.0f, 0.0f).method_39415(colorWithAlpha);
        }
    }

}


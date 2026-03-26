/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.ByteArrayInputStream
 *  java.io.InputStream
 *  java.io.PrintStream
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.Optional
 *  javax.sound.sampled.AudioInputStream
 *  javax.sound.sampled.AudioSystem
 *  javax.sound.sampled.Clip
 *  javax.sound.sampled.Control
 *  javax.sound.sampled.Control$Type
 *  javax.sound.sampled.FloatControl
 *  javax.sound.sampled.FloatControl$Type
 *  javax.sound.sampled.LineEvent
 *  javax.sound.sampled.LineEvent$Type
 *  javax.sound.sampled.LineListener
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_3298
 *  net.minecraft.class_3300
 *  ru.levin.modules.setting.SliderSetting
 */
package ru.levin.util.player;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Optional;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.Control;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.misc.ClientSounds;
import ru.levin.modules.setting.SliderSetting;

public class AudioUtil
implements IMinecraft {
    public static void playSound(String name) {
        class_2960 id = class_2960.method_60655((String)"exosware", (String)("sounds/" + name));
        mc.execute(() -> {
            try {
                Optional resourceOpt = mc.method_1478().method_14486(id);
                if (resourceOpt.isEmpty()) {
                    System.err.println("Sound resource not found: " + String.valueOf((Object)id));
                    return;
                }
                class_3298 resource = (class_3298)resourceOpt.get();
                InputStream in = resource.method_14482();
                try {
                    byte[] soundData = in.readAllBytes();
                    float volume = (float)Manager.FUNCTION_MANAGER.clientSounds.volume.get().intValue() / 100.0f;
                    new Thread(() -> AudioUtil.playSoundFromBytes(soundData, volume)).start();
                    if (in == null) return;
                }
                catch (Throwable soundData) {
                    if (in == null) throw soundData;
                    try {
                        in.close();
                        throw soundData;
                    }
                    catch (Throwable volume) {
                        soundData.addSuppressed(volume);
                    }
                    throw soundData;
                }
                {
                    in.close();
                    return;
                }
            }
            catch (Exception e) {
                System.err.println("Error loading sound: " + e.getMessage());
            }
        });
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void playSoundFromBytes(byte[] soundData, float volume) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream((InputStream)new ByteArrayInputStream(soundData));
            try {
                Clip clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                FloatControl gainControl = (FloatControl)clip.getControl((Control.Type)FloatControl.Type.MASTER_GAIN);
                float dB = (float)(20.0 * Math.log10((double)volume));
                gainControl.setValue(Math.min((float)Math.max((float)dB, (float)gainControl.getMinimum()), (float)gainControl.getMaximum()));
                clip.start();
                clip.addLineListener(e -> {
                    if (e.getType() == LineEvent.Type.STOP) {
                        clip.close();
                    }
                });
                if (audioInputStream == null) return;
            }
            catch (Throwable clip) {
                if (audioInputStream == null) throw clip;
                try {
                    audioInputStream.close();
                    throw clip;
                }
                catch (Throwable gainControl) {
                    clip.addSuppressed(gainControl);
                }
                throw clip;
            }
            {
                audioInputStream.close();
                return;
            }
        }
        catch (Exception e2) {
            System.err.println("Error playing sound: " + e2.getMessage());
        }
    }
}


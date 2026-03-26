/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package ru.levin.util;

import java.util.ArrayList;
import java.util.List;

public class KeyMappings {
    public static List<String> getAllKeys() {
        int i;
        ArrayList keys = new ArrayList();
        for (i = 1; i <= 8; ++i) {
            keys.add((Object)("MOUSE" + i));
        }
        for (int key = 32; key <= 348; ++key) {
            String name = KeyMappings.keyMappings(key);
            if (name.equals((Object)"NONE") || keys.contains((Object)name)) continue;
            keys.add((Object)name);
        }
        for (i = 0; i <= 9; ++i) {
            keys.add((Object)("NUM" + i));
        }
        keys.add((Object)"NUM.");
        keys.add((Object)"NUM/");
        keys.add((Object)"NUM*");
        keys.add((Object)"NUM-");
        keys.add((Object)"NUM+");
        keys.add((Object)"NUMENTER");
        keys.add((Object)"NUM=");
        keys.add((Object)"LSHIFT");
        keys.add((Object)"LCONTROL");
        keys.add((Object)"LALT");
        keys.add((Object)"LSUPER");
        keys.add((Object)"RSHIFT");
        keys.add((Object)"RCONTROL");
        keys.add((Object)"RALT");
        keys.add((Object)"RSUPER");
        keys.add((Object)"MENU");
        for (i = 1; i <= 12; ++i) {
            keys.add((Object)("F" + i));
        }
        return keys;
    }

    public static String keyMappings(int keyCode) {
        String string;
        if (keyCode < -1) {
            String string2;
            int mouseButton = -keyCode - 2;
            switch (mouseButton) {
                case 0: {
                    string2 = "MOUSE1";
                    break;
                }
                case 1: {
                    string2 = "MOUSE2";
                    break;
                }
                case 2: {
                    string2 = "MOUSE3";
                    break;
                }
                case 3: {
                    string2 = "MOUSE4";
                    break;
                }
                case 4: {
                    string2 = "MOUSE5";
                    break;
                }
                case 5: {
                    string2 = "MOUSE6";
                    break;
                }
                case 6: {
                    string2 = "MOUSE7";
                    break;
                }
                case 7: {
                    string2 = "MOUSE8";
                    break;
                }
                default: {
                    string2 = "NONE";
                }
            }
            return string2;
        }
        switch (keyCode) {
            case 32: {
                string = "SPACE";
                break;
            }
            case 39: {
                string = "'";
                break;
            }
            case 44: {
                string = ",";
                break;
            }
            case 45: {
                string = "-";
                break;
            }
            case 46: {
                string = ".";
                break;
            }
            case 47: {
                string = "/";
                break;
            }
            case 48: {
                string = "0";
                break;
            }
            case 49: {
                string = "1";
                break;
            }
            case 50: {
                string = "2";
                break;
            }
            case 51: {
                string = "3";
                break;
            }
            case 52: {
                string = "4";
                break;
            }
            case 53: {
                string = "5";
                break;
            }
            case 54: {
                string = "6";
                break;
            }
            case 55: {
                string = "7";
                break;
            }
            case 56: {
                string = "8";
                break;
            }
            case 57: {
                string = "9";
                break;
            }
            case 59: {
                string = ";";
                break;
            }
            case 61: {
                string = "=";
                break;
            }
            case 65: {
                string = "A";
                break;
            }
            case 66: {
                string = "B";
                break;
            }
            case 67: {
                string = "C";
                break;
            }
            case 68: {
                string = "D";
                break;
            }
            case 69: {
                string = "E";
                break;
            }
            case 70: {
                string = "F";
                break;
            }
            case 71: {
                string = "G";
                break;
            }
            case 72: {
                string = "H";
                break;
            }
            case 73: {
                string = "I";
                break;
            }
            case 74: {
                string = "J";
                break;
            }
            case 75: {
                string = "K";
                break;
            }
            case 76: {
                string = "L";
                break;
            }
            case 77: {
                string = "M";
                break;
            }
            case 78: {
                string = "N";
                break;
            }
            case 79: {
                string = "O";
                break;
            }
            case 80: {
                string = "P";
                break;
            }
            case 81: {
                string = "Q";
                break;
            }
            case 82: {
                string = "R";
                break;
            }
            case 83: {
                string = "S";
                break;
            }
            case 84: {
                string = "T";
                break;
            }
            case 85: {
                string = "U";
                break;
            }
            case 86: {
                string = "V";
                break;
            }
            case 87: {
                string = "W";
                break;
            }
            case 88: {
                string = "X";
                break;
            }
            case 89: {
                string = "Y";
                break;
            }
            case 90: {
                string = "Z";
                break;
            }
            case 91: {
                string = "[";
                break;
            }
            case 92: {
                string = "\\";
                break;
            }
            case 93: {
                string = "]";
                break;
            }
            case 96: {
                string = "`";
                break;
            }
            case 256: {
                string = "ESCAPE";
                break;
            }
            case 257: {
                string = "ENTER";
                break;
            }
            case 258: {
                string = "TAB";
                break;
            }
            case 259: {
                string = "BACKSPACE";
                break;
            }
            case 260: {
                string = "INSERT";
                break;
            }
            case 261: {
                string = "DELETE";
                break;
            }
            case 262: {
                string = "RIGHT";
                break;
            }
            case 263: {
                string = "LEFT";
                break;
            }
            case 264: {
                string = "DOWN";
                break;
            }
            case 265: {
                string = "UP";
                break;
            }
            case 266: {
                string = "PAGEUP";
                break;
            }
            case 267: {
                string = "PAGEDOWN";
                break;
            }
            case 268: {
                string = "HOME";
                break;
            }
            case 269: {
                string = "END";
                break;
            }
            case 280: {
                string = "CAPSLOCK";
                break;
            }
            case 281: {
                string = "SCROLLLOCK";
                break;
            }
            case 282: {
                string = "NUMLOCK";
                break;
            }
            case 283: {
                string = "PRINTSCREEN";
                break;
            }
            case 284: {
                string = "PAUSE";
                break;
            }
            case 290: {
                string = "F1";
                break;
            }
            case 291: {
                string = "F2";
                break;
            }
            case 292: {
                string = "F3";
                break;
            }
            case 293: {
                string = "F4";
                break;
            }
            case 294: {
                string = "F5";
                break;
            }
            case 295: {
                string = "F6";
                break;
            }
            case 296: {
                string = "F7";
                break;
            }
            case 297: {
                string = "F8";
                break;
            }
            case 298: {
                string = "F9";
                break;
            }
            case 299: {
                string = "F10";
                break;
            }
            case 300: {
                string = "F11";
                break;
            }
            case 301: {
                string = "F12";
                break;
            }
            case 320: {
                string = "NUM0";
                break;
            }
            case 321: {
                string = "NUM1";
                break;
            }
            case 322: {
                string = "NUM2";
                break;
            }
            case 323: {
                string = "NUM3";
                break;
            }
            case 324: {
                string = "NUM4";
                break;
            }
            case 325: {
                string = "NUM5";
                break;
            }
            case 326: {
                string = "NUM6";
                break;
            }
            case 327: {
                string = "NUM7";
                break;
            }
            case 328: {
                string = "NUM8";
                break;
            }
            case 329: {
                string = "NUM9";
                break;
            }
            case 330: {
                string = "NUM.";
                break;
            }
            case 331: {
                string = "NUM/";
                break;
            }
            case 332: {
                string = "NUM*";
                break;
            }
            case 333: {
                string = "NUM-";
                break;
            }
            case 334: {
                string = "NUM+";
                break;
            }
            case 335: {
                string = "NUMENTER";
                break;
            }
            case 336: {
                string = "NUM=";
                break;
            }
            case 340: {
                string = "LSHIFT";
                break;
            }
            case 341: {
                string = "LCONTROL";
                break;
            }
            case 342: {
                string = "LALT";
                break;
            }
            case 343: {
                string = "LSUPER";
                break;
            }
            case 344: {
                string = "RSHIFT";
                break;
            }
            case 345: {
                string = "RCONTROL";
                break;
            }
            case 346: {
                string = "RALT";
                break;
            }
            case 347: {
                string = "RSUPER";
                break;
            }
            case 348: {
                string = "MENU";
                break;
            }
            default: {
                string = "NONE";
            }
        }
        return string;
    }

    /*
     * Exception decompiling
     */
    public static int keyCode(String name) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.b.a.a.c.y$c
        // org.benf.cfr.reader.b.a.a.c.y.c(SwitchStringRewriter.java:253)
        // org.benf.cfr.reader.b.a.a.c.y.a(SwitchStringRewriter.java:30)
        // org.benf.cfr.reader.b.a.a.c.y$b.a(SwitchStringRewriter.java:217)
        // org.benf.cfr.reader.b.a.a.c.b.m.a(ResetAfterTest.java:24)
        // org.benf.cfr.reader.b.a.a.c.b.e.a(KleeneN.java:24)
        // org.benf.cfr.reader.b.a.a.c.b.k.a(MatchSequence.java:26)
        // org.benf.cfr.reader.b.a.a.c.b.m.a(ResetAfterTest.java:23)
        // org.benf.cfr.reader.b.a.a.c.y.a(SwitchStringRewriter.java:102)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:722)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1154)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:652)
        // java.lang.Thread.run(Thread.java:1563)
        throw new IllegalStateException("Decompilation failed");
    }
}


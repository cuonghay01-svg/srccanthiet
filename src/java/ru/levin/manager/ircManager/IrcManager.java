/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedReader
 *  java.io.BufferedWriter
 *  java.io.Closeable
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.PrintStream
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.Exception
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.net.InetSocketAddress
 *  java.net.Socket
 *  java.net.SocketAddress
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.security.Key
 *  java.util.Collections
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.CompletableFuture
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.ScheduledExecutorService
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 *  javax.crypto.Mac
 *  javax.crypto.spec.SecretKeySpec
 *  net.minecraft.class_2561
 *  net.minecraft.class_2583
 *  net.minecraft.class_310
 *  net.minecraft.class_329
 *  net.minecraft.class_338
 *  net.minecraft.class_5250
 *  net.minecraft.class_5251
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.manager.ircManager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Reader;
import java.io.Writer;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_338;
import net.minecraft.class_5250;
import net.minecraft.class_5251;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.misc.IRC;

public class IrcManager {
    private final String cheatName = "ExosWare";
    private final String secretKey = "levinAntiKotopishka";
    private volatile Socket socket;
    private volatile BufferedReader in;
    private volatile BufferedWriter out;
    public volatile String nickname;
    public static final List<String> MESSAGES = new CopyOnWriteArrayList();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread t = new Thread(r, "IRC-Scheduler");
        t.setDaemon(true);
        return t;
    });
    private final ExecutorService readerService = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "IRC-Reader");
        t.setDaemon(true);
        return t;
    });
    private final ExecutorService writerService = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "IRC-Writer");
        t.setDaemon(true);
        return t;
    });
    private final Object connectLock = new Object();
    private volatile boolean connecting = false;
    private static final int CONNECT_TIMEOUT_MS = 5000;
    private static final long RETRY_DELAY_MS = 15000L;
    private final Set<String> ignoredNicks = ConcurrentHashMap.newKeySet();
    private final BlockingQueue<String> messageQueue = new LinkedBlockingQueue();

    public void connect(String username) {
        this.nickname = username;
        this.scheduleConnect(0L);
        this.startWriter();
    }

    private void scheduleConnect(long delayMillis) {
        this.scheduler.schedule(this::tryConnect, delayMillis, TimeUnit.MILLISECONDS);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void tryConnect() {
        Object object = this.connectLock;
        synchronized (object) {
            if (this.connecting) {
                return;
            }
            this.connecting = true;
        }
        try {
            this.closeConnection();
            Object s = new Socket();
            s.connect((SocketAddress)new InetSocketAddress("11.1.1", 3025), 5000);
            s.setTcpNoDelay(true);
            s.setKeepAlive(true);
            BufferedReader newIn = new BufferedReader((Reader)new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8));
            BufferedWriter newOut = new BufferedWriter((Writer)new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8));
            String nonce = newIn.readLine();
            if (nonce == null || nonce.isEmpty()) {
                throw new IOException("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c nonce");
            }
            String hmac = this.hmacSha256("levinAntiKotopishka", nonce + this.nickname);
            newOut.write("ExosWare:" + this.nickname + ":" + hmac + "\n");
            newOut.flush();
            this.socket = s;
            this.in = newIn;
            this.out = newOut;
            this.startReading();
            this.logToClient("\u041f\u043e\u0434\u043a\u043b\u044e\u0447\u0435\u043d\u0438\u0435 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u043e");
        }
        catch (IOException e) {
            this.logToClient("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0438\u0442\u044c\u0441\u044f. \u041f\u043e\u0432\u0442\u043e\u0440 \u0447\u0435\u0440\u0435\u0437 15 \u0441\u0435\u043a\u0443\u043d\u0434...");
            this.scheduleConnect(15000L);
        }
        finally {
            Object e = this.connectLock;
            synchronized (e) {
                this.connecting = false;
            }
        }
    }

    private void startReading() {
        this.readerService.submit(() -> {
            try {
                String line;
                while (!Thread.currentThread().isInterrupted() && this.in != null && (line = this.in.readLine()) != null) {
                    this.messageClient(line);
                }
            }
            catch (IOException line) {
            }
            finally {
                this.reconnect();
            }
        });
    }

    private void reconnect() {
        this.closeConnection();
        this.scheduleConnect(15000L);
    }

    private void closeConnection() {
        this.closeQuietly((Closeable)this.in);
        this.closeQuietly((Closeable)this.out);
        if (this.socket != null) {
            try {
                this.socket.close();
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
        this.in = null;
        this.out = null;
        this.socket = null;
    }

    public void messageHost(String msg) {
        if (msg == null || msg.trim().isEmpty()) {
            return;
        }
        this.messageQueue.offer((Object)msg);
        this.messageClient("[IRC \u2022 ExosWare] \u00bb \u0412\u044b: " + msg);
    }

    public static void addMessage(String msg) {
        MESSAGES.add((Object)msg);
        if (MESSAGES.size() > 200) {
            MESSAGES.remove(0);
        }
    }

    private void startWriter() {
        this.writerService.submit(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    String msg = (String)this.messageQueue.take();
                    BufferedWriter writer = this.out;
                    if (writer != null) {
                        writer.write(msg);
                        writer.newLine();
                        writer.flush();
                        continue;
                    }
                    this.messageQueue.offer((Object)msg);
                    Thread.sleep((long)1000L);
                }
                catch (InterruptedException ignored) {
                    break;
                }
                catch (IOException e) {
                    this.reconnect();
                }
            }
        });
    }

    public void messageClient(String string) {
        if (IMinecraft.mc == null || IMinecraft.mc.field_1724 == null || IMinecraft.mc.field_1687 == null || IMinecraft.mc.field_1705 == null) {
            return;
        }
        String[] parts = string.split(":", 2);
        if (parts.length > 1 && this.isIgnored(parts[0].trim())) {
            return;
        }
        IMinecraft.mc.field_1705.method_1743().method_1812(this.applyGradient(string));
        IrcManager.addMessage(string);
    }

    private class_2561 applyGradient(String string) {
        class_5250 component = class_2561.method_43473();
        int splitIndex = string.indexOf(" \u00bb ");
        String prefix = splitIndex != -1 ? string.substring(0, splitIndex) : string;
        String rest = splitIndex != -1 ? string.substring(splitIndex) : "";
        int length = Math.max((int)prefix.length(), (int)1);
        for (int i = 0; i < length; ++i) {
            float ratio = (float)i / (float)(length - 1);
            int rgb = this.blendColors(8421504, 16777215, ratio);
            component.method_10852((class_2561)class_2561.method_43470((String)String.valueOf((char)prefix.charAt(i))).method_10862(class_2583.field_24360.method_27703(class_5251.method_27717((int)rgb))));
        }
        if (!rest.isEmpty()) {
            component.method_10852((class_2561)class_2561.method_43470((String)rest).method_10862(class_2583.field_24360.method_27703(class_5251.method_27717((int)16777215))));
        }
        return component;
    }

    private int blendColors(int c1, int c2, float ratio) {
        ratio = Math.max((float)0.0f, (float)Math.min((float)1.0f, (float)ratio));
        int r = (int)((float)(c1 >> 16 & 255) * (1.0f - ratio) + (float)(c2 >> 16 & 255) * ratio);
        int g = (int)((float)(c1 >> 8 & 255) * (1.0f - ratio) + (float)(c2 >> 8 & 255) * ratio);
        int b = (int)((float)(c1 & 255) * (1.0f - ratio) + (float)(c2 & 255) * ratio);
        return r << 16 | g << 8 | b;
    }

    public void ignoreNick(String nick) {
        if (nick != null) {
            this.ignoredNicks.add((Object)nick.toLowerCase());
        }
    }

    public void unignoreNick(String nick) {
        if (nick != null) {
            this.ignoredNicks.remove((Object)nick.toLowerCase());
        }
    }

    public boolean isIgnored(String nick) {
        return nick != null && this.ignoredNicks.contains((Object)nick.toLowerCase());
    }

    public Set<String> getIgnoredNicks() {
        return Collections.unmodifiableSet(this.ignoredNicks);
    }

    private void logToClient(String msg) {
        System.out.println(msg);
        if (Manager.FUNCTION_MANAGER.irc.state) {
            this.messageClient(msg);
        }
    }

    private void closeQuietly(Closeable c) {
        try {
            if (c != null) {
                c.close();
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    private String hmacSha256(String key, String data) {
        try {
            Mac mac = Mac.getInstance((String)"HmacSHA256");
            mac.init((Key)new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] hash = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format((String)"%02x", (Object[])new Object[]{b}));
            }
            return sb.toString();
        }
        catch (Exception e) {
            return "";
        }
    }

    public void shutdown() {
        CompletableFuture.runAsync(() -> {
            try {
                this.readerService.shutdownNow();
            }
            catch (Exception exception) {
                // empty catch block
            }
            try {
                this.writerService.shutdownNow();
            }
            catch (Exception exception) {
                // empty catch block
            }
            try {
                this.scheduler.shutdownNow();
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.closeConnection();
        });
    }
}


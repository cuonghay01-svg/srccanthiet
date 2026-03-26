/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedWriter
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.Writer
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.Socket
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.security.MessageDigest
 *  java.security.NoSuchAlgorithmException
 *  java.util.List
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 *  java.util.function.Consumer
 */
package ru.levin.manager.apiManager;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Consumer;

public class ClientAPI {
    private final String host;
    private final int port;
    private final ConcurrentHashMap<String, Boolean> cache = new ConcurrentHashMap();
    private final ExecutorService executor = Executors.newCachedThreadPool();
    private static final String SECRET_KEY = "k0tikBolomotik";

    public ClientAPI(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void isClientUserAsync(String nick, Consumer<Boolean> callback) {
        if (this.cache.containsKey((Object)nick)) {
            callback.accept((Object)((Boolean)this.cache.get((Object)nick)));
            return;
        }
        this.executor.submit(() -> {
            boolean result = this.isClientUser(nick);
            this.cache.put((Object)nick, (Object)result);
            callback.accept((Object)result);
        });
    }

    /*
     * Exception decompiling
     */
    public boolean isClientUser(String nick) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 4[TRYBLOCK]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public void addPlayer(String nick) {
        this.executor.submit(() -> this.sendCommand("add", nick));
    }

    public void removePlayer(String nick) {
        this.executor.submit(() -> this.sendCommand("remove", nick));
    }

    private void sendCommand(String cmd, String nick) {
        try {
            Socket socket;
            socket = new Socket(this.host, this.port);
            try {
                BufferedWriter out = new BufferedWriter((Writer)new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
                try {
                    String hash = this.sha256(SECRET_KEY + nick);
                    out.write(cmd + ":" + hash + ":" + nick + "\n");
                    out.flush();
                }
                catch (Throwable hash) {
                    try {
                        out.close();
                    }
                    catch (Throwable throwable) {
                        hash.addSuppressed(throwable);
                    }
                    throw hash;
                }
                out.close();
            }
            catch (Throwable out) {
                try {
                    socket.close();
                }
                catch (Throwable hash) {
                    out.addSuppressed(hash);
                }
                throw out;
            }
            socket.close();
        }
        catch (IOException socket) {
            // empty catch block
        }
    }

    private String sha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance((String)"SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format((String)"%02x", (Object[])new Object[]{b}));
            }
            return sb.toString();
        }
        catch (NoSuchAlgorithmException e) {
            throw new RuntimeException((Throwable)e);
        }
    }

    public void shutdown() {
        this.executor.shutdownNow();
    }
}


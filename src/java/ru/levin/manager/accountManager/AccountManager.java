/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedReader
 *  java.io.BufferedWriter
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  net.minecraft.class_310
 */
package ru.levin.manager.accountManager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.class_310;
import ru.levin.manager.ClientManager;
import ru.levin.manager.IMinecraft;

public class AccountManager
implements IMinecraft {
    private final File file;
    private final File lastAltFile;
    private final List<String> accounts;
    private String lastSelectedAccount;

    public AccountManager() {
        this.file = new File(class_310.method_1551().field_1697, "files/alts.ew");
        this.lastAltFile = new File(class_310.method_1551().field_1697, "files/lastAlt.ew");
        this.accounts = new ArrayList();
    }

    public void init() {
        this.accounts.clear();
        if (!this.file.exists()) {
            try {
                this.file.getParentFile().mkdirs();
                this.file.createNewFile();
            }
            catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        try {
            BufferedReader reader = new BufferedReader((Reader)new InputStreamReader((InputStream)new FileInputStream(this.file), StandardCharsets.UTF_8));
            try {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    this.accounts.add((Object)line.trim());
                }
            }
            catch (Throwable line) {
                try {
                    reader.close();
                }
                catch (Throwable throwable) {
                    line.addSuppressed(throwable);
                }
                throw line;
            }
            reader.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        this.loadLastAlt();
    }

    public void saveAccounts() {
        try {
            if (!this.file.exists()) {
                this.file.getParentFile().mkdirs();
                this.file.createNewFile();
            }
            BufferedWriter writer = new BufferedWriter((Writer)new OutputStreamWriter((OutputStream)new FileOutputStream(this.file), StandardCharsets.UTF_8));
            try {
                for (String account : this.accounts) {
                    writer.write(account);
                    writer.newLine();
                }
            }
            catch (Throwable throwable) {
                try {
                    writer.close();
                }
                catch (Throwable account) {
                    throwable.addSuppressed(account);
                }
                throw throwable;
            }
            writer.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addAccount(String account) {
        if (account != null && !account.trim().isEmpty() && !this.accounts.contains((Object)account)) {
            this.accounts.add((Object)account.trim());
            this.saveAccounts();
        }
    }

    public void removeAccount(String account) {
        if (this.accounts.remove((Object)account)) {
            this.saveAccounts();
        }
    }

    public void clearAll() {
        this.accounts.clear();
        this.saveAccounts();
    }

    public List<String> getAccounts() {
        return new ArrayList(this.accounts);
    }

    public void setLastSelectedAccount(String account) {
        this.lastSelectedAccount = account;
        this.saveLastAlt();
    }

    public String getLastSelectedAccount() {
        return this.lastSelectedAccount;
    }

    public void saveLastAlt() {
        if (this.lastSelectedAccount == null) {
            return;
        }
        try {
            if (!this.lastAltFile.exists()) {
                this.lastAltFile.getParentFile().mkdirs();
                this.lastAltFile.createNewFile();
            }
            BufferedWriter writer = new BufferedWriter((Writer)new OutputStreamWriter((OutputStream)new FileOutputStream(this.lastAltFile), StandardCharsets.UTF_8));
            try {
                writer.write(this.lastSelectedAccount);
            }
            catch (Throwable throwable) {
                try {
                    writer.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            writer.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadLastAlt() {
        if (!this.lastAltFile.exists()) {
            return;
        }
        try {
            BufferedReader reader;
            block7 : {
                reader = new BufferedReader((Reader)new InputStreamReader((InputStream)new FileInputStream(this.lastAltFile), StandardCharsets.UTF_8));
                try {
                    String line = reader.readLine();
                    if (line == null || line.trim().isEmpty()) break block7;
                    String selected = this.lastSelectedAccount = line.trim();
                    ClientManager.loginAccount(selected);
                }
                catch (Throwable line) {
                    try {
                        reader.close();
                    }
                    catch (Throwable selected) {
                        line.addSuppressed(selected);
                    }
                    throw line;
                }
            }
            reader.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}


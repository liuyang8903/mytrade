package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class n62 implements ik2, ic0 {
    private final Context m;
    private final String n;
    private final File o;
    private final Callable p;
    private final int q;
    private final ik2 r;
    private ba0 s;
    private boolean t;

    public n62(Context context, String str, File file, Callable callable, int i, ik2 ik2Var) {
        v11.e(context, "context");
        v11.e(ik2Var, "delegate");
        this.m = context;
        this.n = str;
        this.o = file;
        this.p = callable;
        this.q = i;
        this.r = ik2Var;
    }

    private final void b(File file, boolean z) {
        ReadableByteChannel newChannel;
        if (this.n != null) {
            newChannel = Channels.newChannel(this.m.getAssets().open(this.n));
            v11.d(newChannel, "newChannel(context.assets.open(copyFromAssetPath))");
        } else if (this.o != null) {
            newChannel = new FileInputStream(this.o).getChannel();
            v11.d(newChannel, "FileInputStream(copyFromFile).channel");
        } else {
            Callable callable = this.p;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                newChannel = Channels.newChannel((InputStream) callable.call());
                v11.d(newChannel, "newChannel(inputStream)");
            } catch (Exception e) {
                throw new IOException("inputStreamCallable exception on call", e);
            }
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.m.getCacheDir());
        createTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(createTempFile).getChannel();
        v11.d(channel, "output");
        em0.a(newChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        v11.d(createTempFile, "intermediateFile");
        c(createTempFile, z);
        if (createTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final void c(File file, boolean z) {
        ba0 ba0Var = this.s;
        if (ba0Var == null) {
            v11.r("databaseConfiguration");
            ba0Var = null;
        }
        ba0Var.getClass();
    }

    private final void e(boolean z) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.m.getDatabasePath(databaseName);
        ba0 ba0Var = this.s;
        ba0 ba0Var2 = null;
        if (ba0Var == null) {
            v11.r("databaseConfiguration");
            ba0Var = null;
        }
        ex1 ex1Var = new ex1(databaseName, this.m.getFilesDir(), ba0Var.s);
        try {
            ex1.c(ex1Var, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    v11.d(databasePath, "databaseFile");
                    b(databasePath, z);
                    ex1Var.d();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            }
            try {
                v11.d(databasePath, "databaseFile");
                int c = r90.c(databasePath);
                if (c == this.q) {
                    ex1Var.d();
                    return;
                }
                ba0 ba0Var3 = this.s;
                if (ba0Var3 == null) {
                    v11.r("databaseConfiguration");
                } else {
                    ba0Var2 = ba0Var3;
                }
                if (ba0Var2.a(c, this.q)) {
                    ex1Var.d();
                    return;
                }
                if (this.m.deleteDatabase(databaseName)) {
                    try {
                        b(databasePath, z);
                    } catch (IOException e2) {
                        Log.w("ROOM", "Unable to copy database file.", e2);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                ex1Var.d();
                return;
            } catch (IOException e3) {
                Log.w("ROOM", "Unable to read database version.", e3);
                ex1Var.d();
                return;
            }
        } catch (Throwable th) {
            ex1Var.d();
            throw th;
        }
        ex1Var.d();
        throw th;
    }

    @Override // defpackage.ik2
    public hk2 H() {
        if (!this.t) {
            e(true);
            this.t = true;
        }
        return a().H();
    }

    @Override // defpackage.ic0
    public ik2 a() {
        return this.r;
    }

    @Override // defpackage.ik2, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        a().close();
        this.t = false;
    }

    public final void d(ba0 ba0Var) {
        v11.e(ba0Var, "databaseConfiguration");
        this.s = ba0Var;
    }

    @Override // defpackage.ik2
    public String getDatabaseName() {
        return a().getDatabaseName();
    }

    @Override // defpackage.ik2
    public void setWriteAheadLoggingEnabled(boolean z) {
        a().setWriteAheadLoggingEnabled(z);
    }
}

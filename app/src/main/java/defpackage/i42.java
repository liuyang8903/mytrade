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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class i42 implements hw2, ee0 {
    private final Context m;
    private final String n;
    private final File o;
    private final Callable p;
    private final int q;
    private final hw2 r;
    private zb0 s;
    private boolean t;

    public i42(Context context, String str, File file, Callable callable, int i, hw2 hw2Var) {
        k61.e(context, "context");
        k61.e(hw2Var, "delegate");
        this.m = context;
        this.n = str;
        this.o = file;
        this.p = callable;
        this.q = i;
        this.r = hw2Var;
    }

    private final void c(File file, boolean z) {
        ReadableByteChannel newChannel;
        if (this.n != null) {
            newChannel = Channels.newChannel(this.m.getAssets().open(this.n));
        } else if (this.o != null) {
            newChannel = new FileInputStream(this.o).getChannel();
        } else {
            Callable callable = this.p;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                newChannel = Channels.newChannel((InputStream) callable.call());
            } catch (Exception e) {
                throw new IOException("inputStreamCallable exception on call", e);
            }
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.m.getCacheDir());
        createTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(createTempFile).getChannel();
        k61.b(channel);
        hp0.a(newChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        k61.b(createTempFile);
        e(createTempFile, z);
        if (createTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final void e(File file, boolean z) {
        zb0 zb0Var = this.s;
        if (zb0Var == null) {
            k61.r("databaseConfiguration");
            zb0Var = null;
        }
        zb0Var.getClass();
    }

    private final void j(boolean z) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.m.getDatabasePath(databaseName);
        zb0 zb0Var = this.s;
        zb0 zb0Var2 = null;
        if (zb0Var == null) {
            k61.r("databaseConfiguration");
            zb0Var = null;
        }
        i62 i62Var = new i62(databaseName, this.m.getFilesDir(), zb0Var.v);
        try {
            i62.c(i62Var, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    k61.b(databasePath);
                    c(databasePath, z);
                    i62Var.d();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            }
            try {
                k61.b(databasePath);
                int e2 = eb0.e(databasePath);
                if (e2 == this.q) {
                    i62Var.d();
                    return;
                }
                zb0 zb0Var3 = this.s;
                if (zb0Var3 == null) {
                    k61.r("databaseConfiguration");
                } else {
                    zb0Var2 = zb0Var3;
                }
                if (zb0Var2.e(e2, this.q)) {
                    i62Var.d();
                    return;
                }
                if (this.m.deleteDatabase(databaseName)) {
                    try {
                        c(databasePath, z);
                        b83 b83Var = b83.a;
                    } catch (IOException e3) {
                        Log.w("ROOM", "Unable to copy database file.", e3);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                i62Var.d();
                return;
            } catch (IOException e4) {
                Log.w("ROOM", "Unable to read database version.", e4);
                i62Var.d();
                return;
            }
        } catch (Throwable th) {
            i62Var.d();
            throw th;
        }
        i62Var.d();
        throw th;
    }

    @Override // defpackage.hw2
    public fw2 O() {
        if (!this.t) {
            j(true);
            this.t = true;
        }
        return b().O();
    }

    @Override // defpackage.ee0
    public hw2 b() {
        return this.r;
    }

    @Override // defpackage.hw2, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        b().close();
        this.t = false;
    }

    public final void g(zb0 zb0Var) {
        k61.e(zb0Var, "databaseConfiguration");
        this.s = zb0Var;
    }

    @Override // defpackage.hw2
    public String getDatabaseName() {
        return b().getDatabaseName();
    }

    @Override // defpackage.hw2
    public void setWriteAheadLoggingEnabled(boolean z) {
        b().setWriteAheadLoggingEnabled(z);
    }
}

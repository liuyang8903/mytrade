package defpackage;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class r90 {
    public static final void a(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        List c = j10.c();
        Cursor J = hk2Var.J("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (J.moveToNext()) {
            try {
                c.add(J.getString(0));
            } finally {
            }
        }
        qu2 qu2Var = qu2.a;
        v00.a(J, null);
        for (String str : j10.a(c)) {
            v11.d(str, "triggerName");
            if (yi2.B(str, "room_fts_content_sync_", false, 2, null)) {
                hk2Var.o("DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    public static final Cursor b(t52 t52Var, kk2 kk2Var, boolean z, CancellationSignal cancellationSignal) {
        v11.e(t52Var, "db");
        v11.e(kk2Var, "sqLiteQuery");
        Cursor z2 = t52Var.z(kk2Var, cancellationSignal);
        if (!z || !(z2 instanceof AbstractWindowedCursor)) {
            return z2;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) z2;
        int count = abstractWindowedCursor.getCount();
        return (Build.VERSION.SDK_INT < 23 || (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) ? d90.a(z2) : z2;
    }

    public static final int c(File file) {
        v11.e(file, "databaseFile");
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            ByteBuffer allocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(allocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            allocate.rewind();
            int i = allocate.getInt();
            v00.a(channel, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                v00.a(channel, th);
                throw th2;
            }
        }
    }
}

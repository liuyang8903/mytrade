package defpackage;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ek2 {
    public static final ek2 a = new ek2();

    private ek2() {
    }

    public static final File a(Context context) {
        v11.e(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        v11.d(noBackupFilesDir, "context.noBackupFilesDir");
        return noBackupFilesDir;
    }
}

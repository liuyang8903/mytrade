package defpackage;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class bw2 {
    public static final bw2 a = new bw2();

    private bw2() {
    }

    public static final File a(Context context) {
        k61.e(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        k61.d(noBackupFilesDir, "getNoBackupFilesDir(...)");
        return noBackupFilesDir;
    }
}

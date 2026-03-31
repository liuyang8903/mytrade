package defpackage;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class xo0 {
    private static File a(Context context, String str, String str2) {
        try {
            File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
            }
            if (!TextUtils.isEmpty(str2)) {
                externalFilesDir = new File(externalFilesDir, str2);
            }
            if (externalFilesDir.mkdirs() || externalFilesDir.exists()) {
                return new File(externalFilesDir, str);
            }
            return null;
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static File b(Context context, String str, String str2) {
        return d(context, str, str2);
    }

    public static File c(Context context, String str, String str2) {
        return a(context, str, str2);
    }

    private static File d(Context context, String str, String str2) {
        if (context == null) {
            return null;
        }
        File file = new File(context.getCacheDir(), str2);
        if (file.exists() || file.mkdirs()) {
            return new File(file, str);
        }
        return null;
    }
}

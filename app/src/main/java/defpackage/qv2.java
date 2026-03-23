package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class qv2 {
    public static Uri a(File file, Context context) {
        Uri b = (file == null || Build.VERSION.SDK_INT < 23) ? null : b(context, context.getPackageName(), file);
        return b == null ? Uri.fromFile(file) : b;
    }

    public static Uri b(Context context, String str, File file) {
        try {
            return FileProvider.h(context, str, file);
        } catch (IllegalArgumentException unused) {
            return Uri.fromFile(file);
        }
    }
}

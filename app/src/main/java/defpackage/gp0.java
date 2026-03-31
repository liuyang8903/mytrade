package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class gp0 {
    public static Uri a(Context context, String str, File file) {
        if (!"Huawei".equalsIgnoreCase(Build.MANUFACTURER) || Build.VERSION.SDK_INT >= 24) {
            return FileProvider.h(context, str, file);
        }
        try {
            return FileProvider.h(context, str, file);
        } catch (IllegalArgumentException unused) {
            return Uri.fromFile(file);
        }
    }
}

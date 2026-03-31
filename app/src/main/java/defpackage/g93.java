package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class g93 {
    public static Uri a(File file, Context context) {
        return b(context, context.getPackageName(), file);
    }

    public static Uri b(Context context, String str, File file) {
        try {
            return FileProvider.h(context, str, file);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}

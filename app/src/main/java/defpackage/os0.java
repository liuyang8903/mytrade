package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import defpackage.ps0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class os0 {
    public static ps0.a a(Context context, Uri uri) {
        return Build.VERSION.SDK_INT < 24 ? new ps0.b(context, uri) : new ps0.c(context, uri);
    }
}

package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import defpackage.uo0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract /* synthetic */ class to0 {
    public static uo0.a a(Context context, Uri uri) {
        return Build.VERSION.SDK_INT < 24 ? new uo0.b(context, uri) : new uo0.c(context, uri);
    }
}
